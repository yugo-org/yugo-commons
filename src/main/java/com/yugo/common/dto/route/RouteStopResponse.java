package com.yugo.common.dto.route;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RouteStopResponse {
    private UUID routeId;
    private String routeCode;
    private String operatorName;
    private UUID stopId;
    private String stopCode;
    private String stopName;
    private Double latitude;
    private Double longitude;
    private Integer sequence;
    private Double distanceFromStart;
}
