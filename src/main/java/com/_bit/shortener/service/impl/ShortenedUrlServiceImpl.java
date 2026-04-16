package com._bit.shortener.service.impl;

import com._bit.shortener.dto.ShortenedUrlResponseDTO;
import com._bit.shortener.mapper.ShortenedUrlMapper;
import com._bit.shortener.model.ShortenedUrl;
import com._bit.shortener.repository.ShortenedUrlRepository;
import com._bit.shortener.service.ShortenedUrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ShortenedUrlServiceImpl implements ShortenedUrlService {
    private final ShortenedUrlRepository shortenedUrlRepository;
    private final ShortenedUrlMapper shortenedUrlMapper;

    @Override
    public void createShortenedUrl(ShortenedUrl shortenedUrl) {
        if (shortenedUrl)
        shortenedUrlRepository.save(shortenedUrl);
    }

    @Override
    public List<ShortenedUrlResponseDTO> getAllShortenedUrls() {
        List<ShortenedUrl> shortenedUrls = shortenedUrlRepository.findAll();

        return shortenedUrls.stream().map(shortenedUrlMapper::toResponseDto).toList();
    }

    @Override
    public ShortenedUrlResponseDTO getShortenedUrlById(UUID id) {
        ShortenedUrl shortenedUrl = shortenedUrlRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shortened Url not found"));

        return shortenedUrlMapper.toResponseDto(shortenedUrl);
    }

    @Override
    public void deleteShortenedUrlById(UUID id) {
        shortenedUrlRepository.deleteById(id);
    }
}
