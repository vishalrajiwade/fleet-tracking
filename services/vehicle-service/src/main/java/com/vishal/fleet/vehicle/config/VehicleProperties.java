package com.vishal.fleet.vehicle.config;

import com.vishal.fleet.vehicle.model.VehicleStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "fleet.vehicle")
public record VehicleProperties(
        @NotNull
        VehicleStatus defaultStatus,

        @Min(1)
        int maxVehicles
) {
}
