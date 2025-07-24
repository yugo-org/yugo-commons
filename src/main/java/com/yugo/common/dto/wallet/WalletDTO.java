package com.yugo.common.dto.wallet;


import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WalletDTO {
    private UUID id;
    private UUID userId;
    private BigDecimal balance;
    private String currency;
    private Integer version;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}