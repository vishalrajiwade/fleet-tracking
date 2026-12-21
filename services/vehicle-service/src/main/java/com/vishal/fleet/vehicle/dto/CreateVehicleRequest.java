package com.vishal.fleet.vehicle.dto;

import com.vishal.fleet.vehicle.model.VehicleType;
import jakarta.validation.constraints.*;

public record CreateVehicleRequest(

        @NotBlank(message = "Registration number is required")
        @Pattern(
                regexp = "^[A-Z]{2}-[0-9]{2}-[A-Z]{1,2}-[0-9]{4}$",
                message = "Registration number must be in the format MH-14-KJ-8746"
        )
        String registrationNumber,

        @NotBlank(message = "Make is required")
        @Size(max = 50, message = "Make must be at most 50 characters")
        String make,

        @NotBlank(message = "Model is required")
        @Size(max = 50, message = "Model must be at most 50 characters")
        String model,

        @Min(value = 2000, message = "Year must be greater than or equal to 2000")
        @Max(value = 2027, message = "Year must be less than or equal to 2027")
        int year,

        @NotNull(message = "Vehicle type is required")
        VehicleType type
) {
}
