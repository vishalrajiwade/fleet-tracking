package com.vishal.fleet.vehicle.dto;

import java.time.Instant;

public record VehicleStatusResponse(
        String service,
        String status,
        Instant timestamp
) {
}
