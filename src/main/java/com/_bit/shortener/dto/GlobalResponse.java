package com._bit.shortener.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GlobalResponse<T> {
    private boolean success;
    private String message;
    private String status;
    private Integer statusCode;
    private T data;
}
