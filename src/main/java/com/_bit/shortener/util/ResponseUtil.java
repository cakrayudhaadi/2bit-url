package com._bit.shortener.util;

import com._bit.shortener.dto.GlobalResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtil {
    public static <T> ResponseEntity<GlobalResponse<T>> build(T data, String message, HttpStatus status) {
        GlobalResponse<T> response = GlobalResponse.<T>builder()
                .data(data)
                .message(message)
                .success(status.is2xxSuccessful())
                .status(status.getReasonPhrase())
                .statusCode(status.value())
                .build();
        return new ResponseEntity<>(response, status);
    }
}
