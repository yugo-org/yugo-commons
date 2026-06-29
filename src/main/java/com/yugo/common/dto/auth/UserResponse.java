package com.yugo.common.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private UUID id;
    private String fullName;
    private String phone;
    private String email;
    private String role;
    private String userType;
    private String kycStatus;
    private boolean phoneVerified;
    private boolean emailVerified;
    private boolean isActive;
    private String avatarUrl;
    private LocalDateTime createdAt;

    private Integer failedVerificationAttempts;
    private LocalDateTime verificationLockUntil;
    private LocalDateTime updatedAt;

}