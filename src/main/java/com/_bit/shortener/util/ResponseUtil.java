package com._bit.shortener.util;

import com._bit.shortener.dto.GlobalResponse;
import com._bit.shortener.exception.StatusException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtil {
    public static <T> ResponseEntity<GlobalResponse<T>> build(T data, String message, HttpStatus status) {
        GlobalResponse<T> response = new GlobalResponse<>();
        response.setSuccess(status.is2xxSuccessful());
        response.setMessage(message);
        response.setHttpStatus(status);
        response.setData(data);

        return new ResponseEntity<>(response, status);
    }
    public static <T> ResponseEntity<GlobalResponse<T>> build(T data, String message, StatusException error) {
        GlobalResponse<T> response = new GlobalResponse<>();
        response.setSuccess(error.getStatus().is2xxSuccessful());
        response.setMessage(message);
        response.setHttpStatus(error.getStatus());
        response.setErrorMessage(error.getMessage());
        response.setData(data);

        return new ResponseEntity<>(response, error.getStatus() );
    }
}
