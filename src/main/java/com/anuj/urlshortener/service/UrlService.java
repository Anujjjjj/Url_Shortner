package com.anuj.urlshortener.service;

import com.anuj.urlshortener.repository.UrlRepository;
import com.anuj.urlshortener.util.Base62Encoder;
import com.anuj.urlshortener.entity.UrlMapping;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UrlService {

    private final UrlRepository repository;
    private final Base62Encoder encoder;

    public String createShortUrl(String longUrl) {

        // 🔍 Check if already exists
        Optional<UrlMapping> existing = repository.findByLongUrl(longUrl);

        if (existing.isPresent()) {
            return existing.get().getShortCode();
        }

        UrlMapping mapping = new UrlMapping();
        mapping.setLongUrl(longUrl);
        mapping.setCreatedAt(LocalDateTime.now());

        mapping = repository.save(mapping);

        String shortCode = encoder.encode(mapping.getId());
        mapping.setShortCode(shortCode);

        repository.save(mapping);

        return shortCode;
    }

    public String getLongUrl(String shortCode) {
        return repository.findByShortCode(shortCode)
                .map(UrlMapping::getLongUrl)
                .orElseThrow(() -> new RuntimeException("URL not found"));
    }

}