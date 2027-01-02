package com.urlshortner.service;

import com.urlshortner.entity.UrlMapping;
import com.urlshortner.repository.UrlMappingRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Optional;

@Service
public class UrlMappingService {

    private final UrlMappingRepository urlMappingRepository;

    private static final String CHARACTERS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final int SHORT_CODE_LENGTH = 7;

    private final SecureRandom random = new SecureRandom();

    // Constructor Injection
    public UrlMappingService(UrlMappingRepository urlMappingRepository) {
        this.urlMappingRepository = urlMappingRepository;
    }

    // Generate and save short URL
    public UrlMapping createShortUrl(String originalUrl) {

        UrlMapping urlMapping = new UrlMapping();

        urlMapping.setOriginalUrl(originalUrl);
        urlMapping.setShortCode(generateUniqueShortCode());

        return urlMappingRepository.save(urlMapping);
    }

    // Generate unique short code
    private String generateUniqueShortCode() {

        String shortCode;

        do {
            StringBuilder builder = new StringBuilder();

            for (int i = 0; i < SHORT_CODE_LENGTH; i++) {
                int index = random.nextInt(CHARACTERS.length());
                builder.append(CHARACTERS.charAt(index));
            }

            shortCode = builder.toString();

        } while (urlMappingRepository.existsByShortCode(shortCode));

        return shortCode;
    }

    // Retrieve URL using short code
    public Optional<UrlMapping> getUrlByShortCode(String shortCode) {
        return urlMappingRepository.findByShortCode(shortCode);
    }
}