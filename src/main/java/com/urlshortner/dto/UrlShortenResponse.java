package com.urlshortner.dto;

public class UrlShortenResponse {

    private String shortCode;
    private String shortUrl;

    public UrlShortenResponse(String shortCode, String shortUrl) {
        this.shortCode = shortCode;
        this.shortUrl = shortUrl;
    }

    public String getShortCode() {
        return shortCode;
    }

    public String getShortUrl() {
        return shortUrl;
    }
}