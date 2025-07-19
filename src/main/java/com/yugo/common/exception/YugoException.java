package com.yugo.common.exception;

public abstract class YugoException extends RuntimeException {
    private final String errorCode;

    protected YugoException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}