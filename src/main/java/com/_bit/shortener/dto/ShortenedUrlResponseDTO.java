package com._bit.shortener.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ShortenedUrlResponseDTO {
    private String url;
    private String shortenedUrl;
    private LocalDate expiredAt;
}
