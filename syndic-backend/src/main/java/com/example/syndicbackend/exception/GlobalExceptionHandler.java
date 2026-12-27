package com.example.syndicbackend.exception;


import com.example.syndicbackend.common.dto.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler  {

    private ApiError buildError(
            HttpStatus status,
            String message,
            String path,
            Map<String, String> validationErrors) {

        return ApiError.builder()
                .timestamp(Instant.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .message(message)
                .path(path)
                .validationErrors(validationErrors)
                .build();
    }

}
