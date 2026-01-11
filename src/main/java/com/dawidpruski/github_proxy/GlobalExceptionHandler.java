package com.dawidpruski.github_proxy;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiError> handle(ResponseStatusException e) {
        int status = e.getStatusCode().value();
        String message = e.getReason();
        return ResponseEntity.status(status).body(new ApiError(status, message));
    }
}
