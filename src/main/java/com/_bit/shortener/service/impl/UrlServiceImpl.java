package com._bit.shortener.service.impl;

import com._bit.shortener.constant.Rng;
import com._bit.shortener.dto.ShortenedUrlResponseDTO;
import com._bit.shortener.exception.StatusException;
import com._bit.shortener.mapper.ShortenedUrlMapper;
import com._bit.shortener.model.Url;
import com._bit.shortener.repository.UrlRepository;
import com._bit.shortener.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService {
    private final UrlRepository urlRepository;
    private final ShortenedUrlMapper shortenedUrlMapper;

    @Override
    public String createShortenedUrl(Url url) {
        try {
            urlRepository.save(url);
        } catch (DataIntegrityViolationException e) {
            throw new StatusException("Shortened Url is already exists", HttpStatus.CONFLICT);
        }

        if (!StringUtils.hasLength(url.getShortenedUrl())) {
            String codeShortenedUrl = Rng.calculateCode(url.getId());
            url.setShortenedUrl(codeShortenedUrl);
            urlRepository.save(url);
        }

        return url.getShortenedUrl();
    }

    @Override
    public List<ShortenedUrlResponseDTO> getAllUrls() {
        List<Url> urls = urlRepository.findAll();

        return urls.stream().map(shortenedUrlMapper::toResponseDto).toList();
    }

    @Override
    public ShortenedUrlResponseDTO getUrlById(Integer id) {
        Url url = urlRepository.findById(id)
                .orElseThrow(() -> new StatusException("Shortened Url not found", HttpStatus.NOT_FOUND));

        return shortenedUrlMapper.toResponseDto(url);
    }

    @Override
    public String getUrlByShortenedUrl(String shortenedUrl) {
        String url = urlRepository.findUrlByShortenedUrl(shortenedUrl);
        if (url == null) {
            throw new StatusException("Shortened Url is already exists", HttpStatus.NOT_FOUND);
        }

        return url;
    }

    @Override
    public void deleteUrlByShortenedUrl(String shortenedUrl) {
        urlRepository.deleteUrlByShortenedUrl(shortenedUrl);
    }
}
