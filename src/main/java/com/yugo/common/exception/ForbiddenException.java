package com.yugo.common.exception;

public class ForbiddenException extends RuntimeException {
    private final String errorCode;

    public ForbiddenException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
