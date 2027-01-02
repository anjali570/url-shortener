package com.urlshortner.controller;

import com.urlshortner.dto.UrlShortenRequest;
import com.urlshortner.dto.UrlShortenResponse;
import com.urlshortner.entity.UrlMapping;
import com.urlshortner.service.UrlMappingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
//@RequestMapping("/api/urls")
public class UrlMappingController {

    private final UrlMappingService urlMappingService;

    public UrlMappingController(UrlMappingService urlMappingService) {
        this.urlMappingService = urlMappingService;
    }

    // API to generate short URL
    @PostMapping("/api/urls/shorten")
    public ResponseEntity<UrlShortenResponse> createShortUrl(
            @Valid @RequestBody UrlShortenRequest request) {

        UrlMapping savedUrl =
                urlMappingService.createShortUrl(request.getOriginalUrl());

        String shortUrl = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .path("/{shortCode}")
                .buildAndExpand(savedUrl.getShortCode())
                .toUriString();

        UrlShortenResponse response = new UrlShortenResponse(
                savedUrl.getShortCode(),
                shortUrl
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // API to redirect to original URL
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirectToOriginalUrl(
            @PathVariable String shortCode) {

        return urlMappingService.getUrlByShortCode(shortCode)
                .map(urlMapping -> ResponseEntity
                        .status(HttpStatus.FOUND)
                        .location(URI.create(urlMapping.getOriginalUrl()))
                        .<Void>build())
                .orElse(ResponseEntity.notFound().build());
    }
}