package com.vishal.fleet.vehicle.exception;

import java.util.UUID;

public class VehicleNotFoundException extends RuntimeException{
    public VehicleNotFoundException(UUID id) {
        super("Vehicle not found: " + id);
    }
}
