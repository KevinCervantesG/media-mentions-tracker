package com.meltwaterprep.mentions.dto;

import jakarta.validation.constraints.NotBlank;

/** Inbound payload for registering a media source. */
public record CreateSourceRequest(
        @NotBlank(message = "name is required") String name,
        @NotBlank(message = "type is required") String type,
        String url) {
}
