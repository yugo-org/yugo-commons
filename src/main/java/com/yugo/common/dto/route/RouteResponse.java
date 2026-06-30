package com.yugo.common.dto.route;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(
        name = "RouteResponse",
        description = "Response object containing route details"
)
public class RouteResponse {
    @Schema(
            description = "Unique identifier for the route",
            example = "550e8400-e29b-41d4-a716-446655440000"
    )
    private UUID routeId;

    @Schema(
            description = "Unique route code (e.g. R01)",
            example = "R01"
    )
    private String code;

    @Schema(
            description = "Human-readable name for the route",
            example = "City Center to Airport"
    )
    private String name;

    @Schema(
            description = "Base fare for the route in Nepalese Rupees",
            example = "15.00"
    )
    private BigDecimal baseFare;

    @Schema(description = "Fare mode: FLAT or DISTANCE", example = "DISTANCE")
    private String fareMode;

    @Schema(description = "Fixed fare when fareMode=FLAT (NPR)", example = "25.00")
    private BigDecimal flatFare;

    @Schema(description = "Per-km rate when fareMode=DISTANCE (NPR/km)", example = "2.50")
    private BigDecimal farePerKm;

    @Schema(
            description = "Route polyline as GeoJSON LineString geometry — use with Leaflet/Mapbox to draw the route on a map",
            example = "{\"type\":\"LineString\",\"coordinates\":[[85.38,27.67],[85.31,27.70]]}"
    )
    private String path;

    private Boolean isActive;

    private Integer stopCount;
}