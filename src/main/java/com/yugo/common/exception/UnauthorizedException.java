package com.yugo.common.exception;

import com.yugo.common.constants.ErrorCodes;

public class UnauthorizedException extends RuntimeException {
    private final String errorCode = ErrorCodes.AUTH_INVALID_CREDENTIALS;

    public UnauthorizedException(String missingOrInvalidAuthentication, String authInvalidCredentials) {
        super("Unauthorized access");
    }
}