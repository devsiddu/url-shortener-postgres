package com.codespire.backend.controllers;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.codespire.backend.dto.UrlRequest;
import com.codespire.backend.dto.UrlResponse;
import com.codespire.backend.entity.ShortUrl;
import com.codespire.backend.service.UrlService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@Validated
@CrossOrigin(origins = "http://localhost:5173")
public class UrlController {

    
    private UrlService service;

    @Value("${app.base-url}")
    private String BASE_URL;


    public UrlController(UrlService service){
        this.service = service;
    }


    @GetMapping("/")
    public ResponseEntity<Map<String, String>> sayHello() {
        Map<String, String> map = new HashMap<>();
        map.put("message", "Hello");
        return ResponseEntity.ok(map);
    }

    @PostMapping("/generate")
    public ResponseEntity<UrlResponse> generate(@Valid @RequestBody UrlRequest request) {

        String originalUrl = request.getOriginalUrl();
        ShortUrl shortUrl = service.generate(originalUrl);

        String fullUrl = BASE_URL + "/" + shortUrl.getShortCode();
        return ResponseEntity.status(HttpStatus.CREATED).body(new UrlResponse(fullUrl));
    }

    @GetMapping("/{shortCode:[A-Za-z0-9]{6}}")
    public ResponseEntity<Void> redirect(@PathVariable("shortCode") String shortCode) {
        ShortUrl shortUrl = service.getByShortCode(shortCode);
        if (shortUrl == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(shortUrl.getOriginalUrl())).build();
    }

}
