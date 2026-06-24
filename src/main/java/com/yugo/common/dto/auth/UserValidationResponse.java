package com.yugo.common.dto.auth;

import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserValidationResponse {
    private UUID userId;
    private String role;
    private boolean isValid;
    private UUID orgId;
}