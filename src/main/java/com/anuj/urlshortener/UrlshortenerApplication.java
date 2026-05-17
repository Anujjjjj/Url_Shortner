package com.anuj.urlshortener;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class UrlshortenerApplication {

    public static void main(String[] args) {
        System.out.println("Starting URL Shortener Application...");
        SpringApplication.run(UrlshortenerApplication.class, args);
    }
}