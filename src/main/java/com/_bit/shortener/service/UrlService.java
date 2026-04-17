package com._bit.shortener.service;

import com._bit.shortener.dto.ShortenedUrlResponseDTO;
import com._bit.shortener.model.Url;

import java.util.List;

public interface UrlService {
    String createShortenedUrl(Url url);
    List<ShortenedUrlResponseDTO> getAllUrls();
    ShortenedUrlResponseDTO getUrlById(Integer id);
    String getUrlByShortenedUrl(String shortenedUrl);
    void deleteUrlByShortenedUrl(String shortenedUrl);
}
