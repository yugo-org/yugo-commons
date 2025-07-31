package com.yugo.common.enums.vehicle;

public enum VehicleTripStatus {
    SCHEDULED,      // Trip is planned but not started
    IN_PROGRESS,    // Trip is currently active
    COMPLETED,      // Trip finished successfully
    CANCELLED,      // Trip was cancelled before completion
    SKIPPED         // Trip was skipped (no operation)
}
