package com.adam.user.shared;

import com.adam.user.shared.exception.InvalidCredentialsException;
import com.adam.user.shared.exception.NotLoggedInException;
import com.adam.user.shared.exception.UnableToChangeException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.Map;

@RestControllerAdvice public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(
            IllegalArgumentException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "BAD_REQUEST",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDataIntegrityViolation(
            DataIntegrityViolationException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "CREDENTIALS_ALREADY_EXIST",
                        "message", "There is already an account associated with the specifiec email address or username."
                ));
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<Map<String, String>> handleInvalidCredentials(
            InvalidCredentialsException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "INVALID_CREDENTIALS",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(UnableToChangeException.class)
    public ResponseEntity<Map<String, String>> handleUnableToChange(
            InvalidCredentialsException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "INVALID_OPERATION",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handleDeserialisation(
            HttpMessageNotReadableException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "INVALID_REQUEST_BODY",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(NotLoggedInException.class)
    public ResponseEntity<Map<String, String>> handleNotIdentity(
            NotLoggedInException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "NO_IDENTITY",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<Map<String, String>> handleInvalidFormat(
            HandlerMethodValidationException ex) {

        return ResponseEntity
                .badRequest()
                .body(Map.of(
                        "error", "INVALID_FORMAT",
                        "message", "The request body does not follow the required format."
                ));
    }
}
