package com.codespire.backend.service;

import org.springframework.stereotype.Service;

import com.codespire.backend.entity.ShortUrl;
import com.codespire.backend.repository.UrlRespository;
import com.codespire.backend.utils.generateShortCode;

@Service
public class UrlService {

    private final UrlRespository ur;

    private final generateShortCode shortCode;

    public UrlService(UrlRespository ur, generateShortCode shortCode) {
        this.shortCode = shortCode;
        this.ur = ur;
    }

    public ShortUrl generate(String originalUrl) {

        return ur.findByOriginalUrl(originalUrl).orElseGet(() -> {
            ShortUrl shortUrl = new ShortUrl();
            shortUrl.setOriginalUrl(originalUrl);

            String code;

            do {
                code = shortCode.generate();
            } while (ur.existsByShortCode(code));
            shortUrl.setShortCode(code);
            return ur.save(shortUrl);
        });

    }

    public ShortUrl getByShortCode(String shortCode) {

        return ur.findByShortCode(shortCode).orElse(null);
    }
}
