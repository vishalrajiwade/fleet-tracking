package com.vishal.fleet.vehicle.dto;

import com.vishal.fleet.vehicle.model.VehicleStatus;
import com.vishal.fleet.vehicle.model.VehicleType;

import java.time.Instant;
import java.util.UUID;

public record VehicleResponse(
        UUID id,
        String registrationNumber,
        String make,
        String model,
        int year,
        VehicleType type,
        VehicleStatus status,
        UUID driverId,
        String driverName,
        Instant createdAt,
        Instant updatedAt
) {
}
