package com.yugo.common.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.support.MissingServletRequestPartException;

import java.time.Instant;

@Slf4j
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
        if (ex instanceof InvalidTokenException) {
            return respond(HttpStatus.UNAUTHORIZED, "Token validation failed");
        }
        if (ex instanceof UnauthorizedException) {
            return respond(HttpStatus.UNAUTHORIZED, "Unauthorized access");
        }
        if (ex instanceof BadCredentialsException) {
            return respond(HttpStatus.UNAUTHORIZED, "Invalid credentials provided");
        }
        if (ex instanceof ApiException apiEx) {
            HttpStatus s = HttpStatus.resolve(parseStatus(apiEx.getErrorCode()));
            return respond(s != null ? s : HttpStatus.BAD_REQUEST, apiEx.getMessage());
        }
        // Spring client-side errors: return a real 400 with the actual reason
        // (these used to fall through to a null-field 500).
        if (ex instanceof MissingServletRequestParameterException
                || ex instanceof MissingServletRequestPartException
                || ex instanceof MethodArgumentTypeMismatchException
                || ex instanceof MethodArgumentNotValidException
                || ex instanceof IllegalArgumentException) {
            return respond(HttpStatus.BAD_REQUEST, ex.getMessage());
        }

        // Genuine unexpected error — log the real cause, return a generic message.
        log.error("Unhandled exception", ex);
        return respond(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred");
    }

    /** Build a fully-populated ApiError response (timestamp, status, error, message, path). */
    protected ResponseEntity<ApiError> respond(HttpStatus status, String message) {
        ApiError error = new ApiError();
        error.setTimestamp(Instant.now());
        error.setStatus(status.value());
        error.setError(status.getReasonPhrase());
        error.setMessage(message != null && !message.isBlank() ? message : status.getReasonPhrase());
        error.setPath(currentPath());
        return ResponseEntity.status(status).body(error);
    }

    private int parseStatus(String code) {
        try {
            return Integer.parseInt(code);
        } catch (Exception e) {
            return 400;
        }
    }

    private String currentPath() {
        try {
            if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes sra) {
                return sra.getRequest().getRequestURI();
            }
        } catch (Exception ignored) {
        }
        return null;
    }
}
