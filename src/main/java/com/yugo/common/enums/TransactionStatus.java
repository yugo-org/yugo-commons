package com.yugo.common.enums;

public enum TransactionStatus {
    PENDING,
    COMPLETED,
    FAILED,
    REVERSED,
    CANCELLED;

    public static TransactionStatus fromKhaltiStatus(String khaltiStatus) {
        return switch (khaltiStatus.toLowerCase()) {
            case "completed" -> COMPLETED;
            case "user canceled" -> CANCELLED;
            default -> FAILED;
        };
    }

}
