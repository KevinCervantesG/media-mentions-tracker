package com.meltwaterprep.mentions.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/** Auto-creates the mentions topic on startup so the demo works out of the box. */
@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic mentionsTopic(@Value("${mentions.kafka.topic}") String topic) {
        return TopicBuilder.name(topic).partitions(3).replicas(1).build();
    }
}
