package com.meltwaterprep.mentions.service;

import com.meltwaterprep.mentions.dto.CreateMentionRequest;
import com.meltwaterprep.mentions.exception.NotFoundException;
import com.meltwaterprep.mentions.messaging.MentionEventPublisher;
import com.meltwaterprep.mentions.model.Mention;
import com.meltwaterprep.mentions.repository.MentionRepository;
import java.time.Instant;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/** Business logic for ingesting, processing, and querying mentions. */
@Service
public class MentionService {

    private static final Logger log = LoggerFactory.getLogger(MentionService.class);

    private final MentionRepository mentionRepository;
    private final MentionEventPublisher publisher;
    private final SentimentAnalyzer sentimentAnalyzer;

    public MentionService(MentionRepository mentionRepository,
                          MentionEventPublisher publisher,
                          SentimentAnalyzer sentimentAnalyzer) {
        this.mentionRepository = mentionRepository;
        this.publisher = publisher;
        this.sentimentAnalyzer = sentimentAnalyzer;
    }

    /** Persists a raw (unprocessed) mention and fires an async processing event. */
    public Mention ingest(CreateMentionRequest request) {
        Instant publishedAt = request.publishedAt() != null ? request.publishedAt() : Instant.now();
        Mention mention = new Mention(request.brand(), request.sourceName(), request.content(), publishedAt);
        Mention saved = mentionRepository.save(mention);
        publisher.publishIngested(saved.getId());
        return saved;
    }

    /** Invoked by the Kafka worker: enrich a mention with sentiment and mark it processed. */
    public void process(String mentionId) {
        Mention mention = mentionRepository.findById(mentionId).orElse(null);
        if (mention == null) {
            log.warn("Mention {} disappeared before processing", mentionId);
            return;
        }
        mention.setSentiment(sentimentAnalyzer.analyze(mention.getContent()));
        mention.setProcessed(true);
        mentionRepository.save(mention);
    }

    public Mention getById(String id) {
        return mentionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Mention not found: " + id));
    }

    public Page<Mention> findByBrand(String brand, Pageable pageable) {
        return mentionRepository.findByBrandIgnoreCase(brand, pageable);
    }

    public long countForBrand(String brand) {
        return mentionRepository.countByBrandIgnoreCase(brand);
    }
}
