package com.yugo.common.dto.auth;

import lombok.Builder;
import lombok.Data;
import java.util.UUID;

@Data
@Builder
public class UserValidationResponse {
    private UUID userId;
    private String role;
    private boolean isValid;
}