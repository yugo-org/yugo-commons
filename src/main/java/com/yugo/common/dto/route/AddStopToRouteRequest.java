package com.yugo.common.dto.route;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class AddStopToRouteRequest {

    // --- Option A: link existing stop ---
    private UUID stopId;

    // --- Option B: create stop inline (required if stopId is null) ---
    private String name;
    private Double latitude;
    private Double longitude;
    private String code;
    private String landmark;
    private String stopClass;
    private Integer detectionRadius;

    // --- Route-stop position (always required) ---
    @NotNull
    private Integer sequence;

    // Optional — auto-calculated from route path if not provided
    private Double distanceFromStart;
}
