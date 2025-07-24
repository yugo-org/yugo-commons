package com.yugo.common.dto.trip;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class TripRequestDTO {
    @NotNull
    private UUID userId;

    @NotNull
    private String tapToken;

    @NotNull
    private UUID startStopId;

    private UUID endStopId; // Optional for tap-in
}