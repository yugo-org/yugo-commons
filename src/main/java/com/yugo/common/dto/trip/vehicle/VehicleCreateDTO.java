package com.yugo.common.dto.trip.vehicle;

import com.yugo.common.enums.vehicle.FuelType;
import com.yugo.common.enums.vehicle.VehicleType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VehicleCreateDTO {
    @NotBlank
    private String registrationNumber;

    @NotNull
    private VehicleType vehicleType;

    private String make;
    private String model;

    @Min(1900)
    private Integer year;

    @Min(1)
    private Integer capacity;

    private FuelType fuelType;

    /** For org fleet vehicles. Mutually exclusive with ownerUserId (set by controller from JWT if null). */
    private java.util.UUID orgId;
}


