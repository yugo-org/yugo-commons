package com.yugo.common.exception;

import com.yugo.common.constants.ErrorCodes;
import feign.FeignException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;

public class YugoErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String methodKey, Response response) {
        return switch (response.status()) {
            // 4xx Errors
            case 400 -> new BadRequestException(
                    "Invalid request",
                    ErrorCodes.INVALID_REQUEST
            );
            case 401 -> new UnauthorizedException(
                    "Missing or invalid authentication",
                    ErrorCodes.AUTH_INVALID_CREDENTIALS
            );
            case 403 -> new ForbiddenException(
                    "Insufficient permissions",
                    ErrorCodes.ACCESS_DENIED
            );
            case 404 -> new ResourceNotFoundException(
                    "Requested resource not found",
                    ErrorCodes.RESOURCE_NOT_FOUND
            );

            // 5xx Errors
            case 500 -> new ServiceUnavailableException(
                    "Internal server error",
                    ErrorCodes.SERVER_ERROR
            );
            case 503 -> new ServiceUnavailableException(
                    "Service temporarily unavailable",
                    ErrorCodes.SERVICE_UNAVAILABLE
            );

            // Default case
            default -> new FeignException.BadRequest(
                    "Unexpected error occurred",
                    response.request(),
                    null,
                    response.headers()

            );
        };
    }
}