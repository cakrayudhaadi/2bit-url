package com._bit.shortener.controller;

import com._bit.shortener.dto.GlobalResponse;
import com._bit.shortener.dto.ShortenedUrlRequestDTO;
import com._bit.shortener.dto.ShortenedUrlResponseDTO;
import com._bit.shortener.exception.StatusException;
import com._bit.shortener.mapper.ShortenedUrlMapper;
import com._bit.shortener.service.UrlService;
import com._bit.shortener.util.ResponseUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/url-shortener")
@RequiredArgsConstructor
public class UrlShortenerController {
    private final UrlService urlService;
    private final ShortenedUrlMapper shortenedUrlMapper;

    @PostMapping("")
    public ResponseEntity<GlobalResponse<String>> createShortenedUrl(@RequestBody ShortenedUrlRequestDTO requestDTO) {
        String shortenedUrl;
        try {
            shortenedUrl = urlService.createShortenedUrl(shortenedUrlMapper.toEntity(requestDTO));
        } catch (StatusException e) {
            return ResponseUtil.build(null, null, e);
        }
        return ResponseUtil.build(shortenedUrl, "Shortened url successfully created", HttpStatus.CREATED);
    }

    @GetMapping("/{shortenedUrl}")
    public ResponseEntity<GlobalResponse<String>> getUrlByShortenedUrl(@PathVariable String shortenedUrl) {
        String url;
        try {
            url = urlService.getUrlByShortenedUrl(shortenedUrl);
        } catch (StatusException e) {
            return ResponseUtil.build(null, null, e);
        }
        return ResponseUtil.build(url, "Shortened url successfully fetched", HttpStatus.OK);
    }

    @GetMapping("")
    public ResponseEntity<List<ShortenedUrlResponseDTO>> getAllShortenedUrls() {
        List<ShortenedUrlResponseDTO> shortenedUrls = urlService.getAllUrls();
        return ResponseEntity.ok(shortenedUrls);
    }

    @DeleteMapping("/{shortenedUrl}")
    public ResponseEntity<ShortenedUrlResponseDTO> deleteUrlByShortenedUrl(@PathVariable String shortenedUrl) {
        urlService.deleteUrlByShortenedUrl(shortenedUrl);
        return ResponseEntity.ok(null);
    }
}
