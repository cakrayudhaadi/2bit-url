package com._bit.shortener.repository;

import com._bit.shortener.model.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UrlRepository extends JpaRepository<Url, Integer> {
    @Query("select url.originalUrl from Url as url where url.shortenedUrl = :shortenedUrl and url.expiredAt > current_date")
    String findUrlByShortenedUrl(String shortenedUrl);

    void deleteUrlByShortenedUrl(String shortenedUrl);
}
