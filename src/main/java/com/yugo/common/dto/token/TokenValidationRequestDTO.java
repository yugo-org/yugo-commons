package com.yugo.common.dto.token;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.UUID;

@Data
public class TokenValidationRequestDTO {
    @NotBlank
    private String token;

    private UUID deviceId; // For NFC validation
}