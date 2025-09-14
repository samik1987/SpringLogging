package com.example.SpringLogging.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class CommonException {

    // Handle Default exceptions (fallback)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGenericException(Exception ex, WebRequest request) {

        ErrorResponseDto error = new ErrorResponseDto(
                "Internal Server Error: " + ex.getMessage(),
                request.getDescription(false),
                1000
        );

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(ArrayIndexOutOfBoundsException.class)
    public ResponseEntity<ErrorResponseDto> arrayIndexOutOfBoundsException(ArrayIndexOutOfBoundsException ex, WebRequest request) {

        ErrorResponseDto error = new ErrorResponseDto(
                "Internal Server Error: " + ex.getMessage(),
                request.getDescription(false),
                1001
        );

        return new ResponseEntity<>(error, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(ArithmeticException.class)
    public ResponseEntity<ErrorResponseDto> arithmeticException(ArithmeticException ex, WebRequest request) {

        ErrorResponseDto error = new ErrorResponseDto(
                "Internal Server Error: " + ex.getMessage(),
                request.getDescription(false),
                1002
        );

        return new ResponseEntity<>(error, HttpStatus.METHOD_NOT_ALLOWED);
    }
    
}
