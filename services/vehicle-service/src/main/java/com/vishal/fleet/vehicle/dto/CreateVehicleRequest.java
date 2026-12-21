package com.vishal.fleet.vehicle.dto;

import com.vishal.fleet.vehicle.model.VehicleType;

public record CreateVehicleRequest(
        String registrationNumber,
        String make,
        String model,
        int year,
        VehicleType type
) {
}
