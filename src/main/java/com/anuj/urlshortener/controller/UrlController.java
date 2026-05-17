package com.anuj.urlshortener.controller;

import com.anuj.urlshortener.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.net.URI;


@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService service;

    @GetMapping("/shorten")
    public String shorten(@RequestParam String url) {
        return service.createShortUrl(url);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirect(@PathVariable String shortCode) {
        String longUrl = service.getLongUrl(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(longUrl))
                .build();
    }
    @GetMapping("/test")
    public String testCreate() {
        return service.createShortUrl("https://google.com");
    }
}