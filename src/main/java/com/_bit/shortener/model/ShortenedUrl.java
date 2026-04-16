package com._bit.shortener.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "shortened_urls")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShortenedUrl {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "url", nullable = false, unique = true)
    private String url;

    @Column(name = "shortened_url", unique = true)
    private String shortenedUrl;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "expired_at")
    private LocalDate expiredAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDate.now();
    }
}
