package com.yugo.common.exception;

public class ResourceNotFoundException extends YugoException {
    public ResourceNotFoundException(String message, String errorCode) {
        super(message, errorCode);
    }
}