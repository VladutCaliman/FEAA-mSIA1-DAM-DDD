package com.adam.post.shared;

import com.adam.common.cookie.exception.NotLoggedInException;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.Map;

@RestControllerAdvice public final class PostGlobalExceptionHandler {
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public final ResponseEntity<Map<String, String>> handleException(
            HttpMessageNotReadableException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "BAD_REQUEST",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public final ResponseEntity<Map<String, String>> handleException(
            HandlerMethodValidationException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "BAD_REQUEST",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(NotLoggedInException.class)
    public final ResponseEntity<Map<String, String>> handleException(
            NotLoggedInException ex) {

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(Map.of(
                        "error", "NOT_LOGGED",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(ExpiredJwtException.class)
    public final ResponseEntity<Map<String, String>> handleException(
            ExpiredJwtException ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_ACCEPTABLE)
                .body(Map.of(
                        "error", "EXPIRED_TOKEN",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public final ResponseEntity<Map<String, String>> handleException(
            IllegalArgumentException ex) {

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(Map.of(
                        "error", "NOT_LOGGED",
                        "message", ex.getMessage()
                ));
    }
}
