package com.yugo.common.dto.token;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditLogDTO {
    private UUID id;
    private Instant occurredAt;
    private UUID userId;
    private byte[] tokenHash;
    private String eventType;
    private String deviceId;
    private boolean success;
    private String message;
    private String clientIp;
    private Map<String, Object> metadata;
}