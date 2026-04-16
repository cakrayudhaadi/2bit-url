package com._bit.shortener.mapper;

import com._bit.shortener.dto.ShortenedUrlRequestDTO;
import com._bit.shortener.dto.ShortenedUrlResponseDTO;
import com._bit.shortener.model.ShortenedUrl;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ShortenedUrlMapper {
    ShortenedUrlResponseDTO toResponseDto(ShortenedUrl shortenedUrl);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    ShortenedUrl toEntity(ShortenedUrlRequestDTO shortenedUrlRequestDTO);
}
