package com.example.syndicbackend.exception;


import com.example.syndicbackend.common.dto.ApiError;
import com.example.syndicbackend.exception.customExeptions.InvalidCredentialsException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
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
    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ApiError> handleInvalidCredentialsExeption(InvalidCredentialsException e , HttpServletRequest request) {

                ApiError apiError = buildError(HttpStatus.UNAUTHORIZED , e.getMessage() , request.getServletPath(), null) ;
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(apiError);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleMethodArgumentNotValidException(MethodArgumentNotValidException e, HttpServletRequest request) {
        HashMap<String , String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error ->{
            errors.put(error.getField(),error.getDefaultMessage());
        });
        ApiError apiError = buildError(HttpStatus.BAD_REQUEST , "validation failed" , request.getServletPath(), errors) ;
        return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }

}
