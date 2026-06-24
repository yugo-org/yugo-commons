package com.yugo.common.dto.trip.vehicle;

import com.yugo.common.enums.vehicle.FuelType;
import com.yugo.common.enums.vehicle.VehicleStatus;
import com.yugo.common.enums.vehicle.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDTO {
    private UUID vehicleId;
    private String registrationNumber;
    private VehicleType vehicleType;
    private String make;
    private String model;
    private Integer year;
    private Integer capacity;
    private FuelType fuelType;
    private VehicleStatus status;
    private LocalDate lastMaintenanceDate;
    private LocalDate nextMaintenanceDate;
    private UUID currentAssignmentId;
    private Instant createdAt;
    private Instant updatedAt;
    private UUID orgId;
    private UUID ownerUserId;
}
