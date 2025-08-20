package com.example.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistException.class)

    public ResponseEntity<Object> UserAlreadyExistExceptionHandler(String message) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(message);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Object> UserNotFoundExceptionHandler(String message) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(message);
    }

    @ExceptionHandler(InvalidCredentials.class)

    public ResponseEntity<Object> InvalidCredentialsExceptionHandler(String message) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(message);
    }

    @ExceptionHandler(ResourceNotFoundException.class)

    public ResponseEntity<Object> ResourceNotFoundExceptionHandler(String message) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(message);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<Object> UnauthorizedExceptionHandler(String message) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(message);
    }
}
