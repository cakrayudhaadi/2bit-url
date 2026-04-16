package com._bit.shortener.controller;

import com._bit.shortener.dto.ShortenedUrlRequestDTO;
import com._bit.shortener.dto.ShortenedUrlResponseDTO;
import com._bit.shortener.mapper.ShortenedUrlMapper;
import com._bit.shortener.service.ShortenedUrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/url-shortener")
@RequiredArgsConstructor
public class UrlShortenerController {
    private final ShortenedUrlService shortenedUrlService;
    private final ShortenedUrlMapper shortenedUrlMapper;

    @PostMapping("")
    public ResponseEntity<ShortenedUrlResponseDTO> createShortenedUrl(@RequestBody ShortenedUrlRequestDTO requestDTO) {
        shortenedUrlService.createShortenedUrl(shortenedUrlMapper.toEntity(requestDTO));
        return ResponseEntity.ok(null);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShortenedUrlResponseDTO> getShortenedUrlById(@PathVariable UUID id) {
        ShortenedUrlResponseDTO shortenedUrlResponse = shortenedUrlService.getShortenedUrlById(id);
        return ResponseEntity.ok(shortenedUrlResponse);
    }

    @GetMapping("")
    public ResponseEntity<List<ShortenedUrlResponseDTO>> getAllShortenedUrls() {
        List<ShortenedUrlResponseDTO> shortenedUrls = shortenedUrlService.getAllShortenedUrls();
        return ResponseEntity.ok(shortenedUrls);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ShortenedUrlResponseDTO> deleteShortenedUrlById(@PathVariable UUID id) {
        shortenedUrlService.deleteShortenedUrlById(id);
        return ResponseEntity.ok(null);
    }
}
