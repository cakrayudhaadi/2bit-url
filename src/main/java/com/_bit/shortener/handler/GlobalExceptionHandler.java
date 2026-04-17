package com._bit.shortener.handler;

import com._bit.shortener.dto.GlobalResponse;
import com._bit.shortener.exception.StatusException;
import com._bit.shortener.util.ResponseUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(StatusException.class)
    public ResponseEntity<GlobalResponse<Object>> handleStatusException(StatusException e) {
        return ResponseUtil.build(null, e.getMessage(), e.getStatus());
    }
}
