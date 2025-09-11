package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class ApiError {
    private String code;
    private String message;
    private Instant timestamp;

    public static ApiError of(String code, String message) {
        return new ApiError(code, message, Instant.now());
    }
}
