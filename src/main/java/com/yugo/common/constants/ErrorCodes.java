package com.yugo.common.constants;

public class ErrorCodes {
    // Auth
    public static final String AUTH_INVALID_CREDENTIALS = "AUTH-001";
    public static final String AUTH_TOKEN_EXPIRED = "AUTH-002";

    // Wallet
    public static final String WALLET_INSUFFICIENT_BALANCE = "WALLET-001";

    // Trip
    public static final String TRIP_INVALID_STATUS = "TRIP-001";

    // Token
    public static final String TOKEN_INVALID = "TOKEN-001";

    public static final String INVALID_REQUEST = "COM-400";
    public static final String ACCESS_DENIED = "COM-403";
    public static final String RESOURCE_NOT_FOUND = "COM-404";
    public static final String SERVER_ERROR = "COM-500";
    public static final String SERVICE_UNAVAILABLE = "COM-503";
}