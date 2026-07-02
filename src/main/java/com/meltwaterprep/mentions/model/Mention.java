package com.meltwaterprep.mentions.model;

import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * A single brand mention scraped from some media source.
 *
 * <p>High-volume, schema-flexible, write-heavy data — the classic case for a document
 * store. Stored in MongoDB rather than MySQL because mentions arrive in large bursts,
 * vary in shape, and are queried by flexible filters rather than rigid joins.
 */
@Document(collection = "mentions")
public class Mention {

    @Id
    private String id;

    @Indexed
    private String brand;

    @Indexed
    private String sourceName;

    private String content;

    /** Sentiment assigned during async processing: POSITIVE / NEUTRAL / NEGATIVE. */
    private String sentiment;

    @Indexed
    private Instant publishedAt;

    private boolean processed;

    public Mention() {
    }

    public Mention(String brand, String sourceName, String content, Instant publishedAt) {
        this.brand = brand;
        this.sourceName = sourceName;
        this.content = content;
        this.publishedAt = publishedAt;
        this.processed = false;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getSentiment() {
        return sentiment;
    }

    public void setSentiment(String sentiment) {
        this.sentiment = sentiment;
    }

    public Instant getPublishedAt() {
        return publishedAt;
    }

    public void setPublishedAt(Instant publishedAt) {
        this.publishedAt = publishedAt;
    }

    public boolean isProcessed() {
        return processed;
    }

    public void setProcessed(boolean processed) {
        this.processed = processed;
    }
}
