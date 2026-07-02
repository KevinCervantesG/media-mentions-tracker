package com.meltwaterprep.mentions.messaging;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Publishes the id of a newly-ingested mention to Kafka so it can be processed
 * asynchronously, keeping the ingest endpoint fast and decoupled from processing.
 */
@Component
public class MentionEventPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${mentions.kafka.topic}")
    private String topic;

    public MentionEventPublisher(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishIngested(String mentionId) {
        // key by mentionId so events for the same mention keep ordering within a partition
        kafkaTemplate.send(topic, mentionId, mentionId);
    }
}
