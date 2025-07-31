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
public class StopDTO {
    private UUID stopId;
    private String code;
    private String name;
    private String landmark;
    private Double latitude;
    private Double longitude;

    private Double detectionRadius;

}
