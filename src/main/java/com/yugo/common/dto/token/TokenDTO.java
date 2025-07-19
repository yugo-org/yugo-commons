package com.yugo.common.dto.token;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TokenDTO {
    private UUID tokenId;
    private UUID userId;
    private LocalDateTime expiresAt;
    private boolean isValid;
}