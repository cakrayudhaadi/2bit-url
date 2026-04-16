package com._bit.shortener.service;

import com._bit.shortener.dto.ShortenedUrlResponseDTO;
import com._bit.shortener.model.ShortenedUrl;

import java.util.List;
import java.util.UUID;

public interface ShortenedUrlService {
    void createShortenedUrl(ShortenedUrl shortenedUrl);
    List<ShortenedUrlResponseDTO> getAllShortenedUrls();
    ShortenedUrlResponseDTO getShortenedUrlById(UUID id);
    void deleteShortenedUrlById(UUID id);
}
