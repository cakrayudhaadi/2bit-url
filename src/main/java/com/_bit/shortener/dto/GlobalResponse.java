package com._bit.shortener.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GlobalResponse<T> {
    private boolean success;
    private String status;
    private Integer statusCode;
    private String message;
    private String errorMessage;
    private T data;

    public void setHttpStatus(HttpStatus status) {
        this.status = status.getReasonPhrase();
        this.statusCode = status.value();
    }
}
