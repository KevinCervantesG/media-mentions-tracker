package com.meltwaterprep.mentions.messaging;

import com.meltwaterprep.mentions.service.MentionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * The asynchronous worker: consumes mention ids off Kafka and runs "processing"
 * (here, a toy sentiment analysis) out of band from the HTTP request path.
 *
 * <p>This is the piece that mirrors Meltwater's real ingest-then-process pipeline.
 */
@Component
public class MentionProcessor {

    private static final Logger log = LoggerFactory.getLogger(MentionProcessor.class);

    private final MentionService mentionService;

    public MentionProcessor(MentionService mentionService) {
        this.mentionService = mentionService;
    }

    @KafkaListener(topics = "${mentions.kafka.topic}", groupId = "${mentions.kafka.group-id}")
    public void onMentionIngested(String mentionId) {
        log.info("Processing mention {}", mentionId);
        mentionService.process(mentionId);
    }
}
