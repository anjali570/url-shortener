package com.urlshortner.dto;

import jakarta.validation.constraints.NotBlank;

public class UrlShortenRequest {

    @NotBlank(message = "Original URL cannot be empty")
    private String originalUrl;

    public String getOriginalUrl() {
        return originalUrl;
    }

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }
}