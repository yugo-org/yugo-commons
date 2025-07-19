package com.yugo.common.exception;

public class BadRequestException extends YugoException {
    public BadRequestException(String message, String errorCode) {
        super(message, errorCode);
    }
}