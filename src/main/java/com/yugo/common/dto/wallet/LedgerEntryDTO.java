package com.yugo.common.dto.wallet;

import com.yugo.common.enums.EntryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LedgerEntryDTO {
    private UUID id;
    private UUID walletId;
    private UUID transactionId;
    private EntryType entryType;
    private Double amount;
    private Double balanceSnapshot;
    private java.time.Instant createdAt;
}