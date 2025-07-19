package com.yugo.common.dto.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class AuthResponse {
    private String accessToken;
    private String refreshToken;
}