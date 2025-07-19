package com.yugo.common.exception;

import lombok.Data;
import java.time.Instant;

@Data
public class ApiError {
    private Instant timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}