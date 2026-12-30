package com.adam.user.shared;

import com.adam.common.cookie.exception.InvalidCredentialsException;
import com.adam.common.cookie.exception.NotLoggedInException;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice public final class UserGlobalExceptionHandler {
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

    @ExceptionHandler(InvalidCredentialsException.class)
    public final ResponseEntity<Map<String, String>> handleException(
            InvalidCredentialsException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "INVALID_CREDENTIALS",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public final ResponseEntity<Map<String, String>> handleException(
            DataIntegrityViolationException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "CANNOT_PERFORM_DB_OPERATION",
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
}
