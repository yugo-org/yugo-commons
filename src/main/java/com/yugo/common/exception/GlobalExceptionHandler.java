package com.yugo.common.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Common exceptions for ALL services
    @ExceptionHandler({
            InvalidTokenException.class,
            UnauthorizedException.class,
            BadCredentialsException.class,
            ApiException.class,
            Exception.class

    })
    public ResponseEntity<ApiError> handleCommonExceptions(Exception ex) {
        ApiError error = new ApiError();

        if (ex instanceof InvalidTokenException) {
            error.setMessage("Token validation failed");
            return ResponseEntity.status(401).body(error);
        }
        else if (ex instanceof UnauthorizedException) {
            error.setMessage("Unauthorized access");
            return ResponseEntity.status(401).body(error);
        }
        else if (ex instanceof ApiException apiEx) {
            error.setMessage(apiEx.getMessage());
            return ResponseEntity.status(Integer.parseInt(apiEx.getErrorCode())).body(error);
        }
        else if ( ex instanceof BadCredentialsException badCredentialsEx) {
            error.setMessage("Invalid credentials provided");
            return ResponseEntity.status(401).body(error);
        }


        // Fallback for unhandled exceptions
        error.setMessage("An unexpected error occurred");
        return ResponseEntity.status(500).body(error);
    }
}