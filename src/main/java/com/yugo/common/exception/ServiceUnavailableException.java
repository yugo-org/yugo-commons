package com.yugo.common.exception;

public class ServiceUnavailableException extends YugoException {
    public ServiceUnavailableException(String message, String errorCode) {
        super(message, errorCode);
    }
}