package com.yugo.common.dto.route;


import io.swagger.v3.oas.annotations.media.Schema;
import com.yugo.common.dto.route.RouteResponse;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@Schema(
        name = "RouteWithStopsResponse",
        description = "Response object containing route details and all associated stops"
)
public class RouteWithStopsResponse {
    @Schema(description = "Route details")
    private RouteResponse route;

    @Schema(description = "List of stops for the route")
    private List<RouteStopResponse> stops;
}