package com.meltwaterprep.mentions;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Media Mentions Tracker.
 *
 * <p>Demonstrates a small but complete backend: a Spring Boot REST API that ingests
 * brand "mentions", publishes them to Kafka for asynchronous processing, stores the
 * processed documents in MongoDB, and keeps relational reference data (sources) in MySQL.
 */
@SpringBootApplication
public class MentionsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MentionsApplication.class, args);
    }
}
