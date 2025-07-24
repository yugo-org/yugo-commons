package com.yugo.common.dto.trip;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class TripResponseDTO {
    private UUID tripId;
    private UUID userId;
    private BigDecimal fare;
    private String status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}