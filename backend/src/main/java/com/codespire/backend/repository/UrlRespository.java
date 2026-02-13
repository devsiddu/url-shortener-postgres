package com.codespire.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.codespire.backend.entity.ShortUrl;
import java.util.Optional;

@Repository
public interface UrlRespository extends JpaRepository<ShortUrl, Long> {
    
    Optional<ShortUrl> findByOriginalUrl(String originalUrl);
    Optional<ShortUrl> findByShortCode(String shortCode);
    boolean existsByShortCode(String shortCode);
}
