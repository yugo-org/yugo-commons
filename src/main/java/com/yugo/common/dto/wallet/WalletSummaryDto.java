package com.yugo.common.dto.wallet;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

// Minimal wallet entry — used for GET /wallets list
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WalletSummaryDto {
    private UUID id;
    private UUID userId;
    private String userFullName;
    private BigDecimal balance;
    private String currency;
}
