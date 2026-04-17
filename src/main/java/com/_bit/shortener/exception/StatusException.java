package com._bit.shortener.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class StatusException extends RuntimeException {
    private final HttpStatus status;

    public StatusException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
