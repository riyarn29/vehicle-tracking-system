package com.vehicle.driver.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DuplicateDriverException.class)
    public ResponseEntity<Map<String, Object>> handleDuplicateDriver(
            DuplicateDriverException ex) {

        Map<String, Object> response = Map.of(
                "message", ex.getMessage(),
                "status", 409
        );

        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        Map<String, Object> response = Map.of(
                "message", message,
                "status", 400
        );

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }
}