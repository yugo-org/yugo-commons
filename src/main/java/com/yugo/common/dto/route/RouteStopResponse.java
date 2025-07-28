package com.yugo.common.dto.route;



import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data
public class RouteStopResponse {
    private UUID routeId;
    private UUID stopId;
    private String stopName;
    private Integer sequence;
    private BigDecimal distanceFromStart;
}
