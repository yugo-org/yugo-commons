package com.yugo.common.dto.wallet;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

// Full wallet detail — used for GET /wallets/{userId}
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class WalletDTO {
    private UUID id;
    private UUID userId;
    private String userFullName;
    private String userPhone;
    private String userRole;
    private BigDecimal balance;
    private BigDecimal lockedBalance;
    private String currency;
    private Integer version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}