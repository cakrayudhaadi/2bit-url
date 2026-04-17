package com._bit.shortener.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "shortened_urls")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Url {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Integer id;

    @Column(name = "original_url", nullable = false, unique = true)
    private String originalUrl;

    @Column(name = "shortened_url", unique = true)
    private String shortenedUrl;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "expired_at")
    private LocalDate expiredAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDate.now();

        if (this.expiredAt == null) {
            this.expiredAt = LocalDate.now().plusMonths(1);
        }
    }
}
