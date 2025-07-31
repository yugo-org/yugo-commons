package com.yugo.common.dto.wallet;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.yugo.common.enums.TransactionStatus;
import com.yugo.common.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDto {
    private UUID id;
    private TransactionType type;
    private BigDecimal amount;
    private TransactionStatus status;
    private Instant createdAt;
    private String paymentUrl; // For Khalti

}