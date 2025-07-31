package com.yugo.common.dto.token.device;


import lombok.*;
import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TapDeviceDTO {
    private UUID id;
    private String deviceId;
    private String deviceName;
    private UUID vehicleId;
    private String publicKey;
    private String curveType;
    private int keyVersion;
    private String hsmKeyIdentifier;
    private boolean isActive;
    private Instant createdAt;
    private Instant updatedAt;
}
