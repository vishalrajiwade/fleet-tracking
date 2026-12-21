package com.vishal.fleet.vehicle.model;

import java.time.Instant;
import java.util.UUID;

public record Vehicle(
        UUID id,
        String registrationNumber,
        String make,
        String model,
        int year,
        VehicleType type,
        VehicleStatus status,
        Instant createdAt
) {
}
