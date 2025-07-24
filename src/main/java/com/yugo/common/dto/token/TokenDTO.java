package com.yugo.common.dto.token;

import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenDTO {
    private UUID id;
    private UUID userId;
    private byte[] tokenHash;
    private UUID nonce;
    private UUID deviceId;
    private Instant issuedAt;
    private Instant expiresAt;
    private Instant createdAt;
}