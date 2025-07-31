package com.yugo.common.dto.trip.vehicle;

import com.yugo.common.enums.vehicle.VehicleTripStatus;
import lombok.*;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleTripResponse {
    private UUID tripId;
    private UUID vehicleId;
    private UUID operatorId;
    private UUID routeId;
    private UUID assignmentId;
    private VehicleTripStatus status;
    private OffsetDateTime scheduledStart;
    private OffsetDateTime actualStart;
    private OffsetDateTime actualEnd;
    private UUID currentStopId;
    private UUID nextStopId;
    private String notes;
    private OffsetDateTime createdAt;
    private OffsetDateTime lastUpdated;
}