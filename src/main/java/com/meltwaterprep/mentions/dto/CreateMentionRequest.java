package com.meltwaterprep.mentions.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.Instant;

/**
 * Inbound payload for ingesting a mention. A DTO (not the entity) so the API contract
 * is decoupled from the persistence model and can be validated independently.
 */
public record CreateMentionRequest(
        @NotBlank(message = "brand is required") String brand,
        @NotBlank(message = "sourceName is required") String sourceName,
        @NotBlank(message = "content is required") String content,
        Instant publishedAt) {
}
