package com.yugo.common.dto.trip.vehicle;

import com.yugo.common.enums.vehicle.VehicleStatus;
import com.yugo.common.enums.vehicle.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleSummaryDTO {
    private UUID vehicleId;
    private String registrationNumber;
    private VehicleType vehicleType;
    private VehicleStatus status;
    private Integer capacity;
    private UUID orgId;
    private UUID ownerUserId;
}
