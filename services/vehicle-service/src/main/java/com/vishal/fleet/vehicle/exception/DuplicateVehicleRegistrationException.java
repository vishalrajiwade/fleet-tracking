package com.vishal.fleet.vehicle.exception;

public class DuplicateVehicleRegistrationException extends RuntimeException{
    public DuplicateVehicleRegistrationException(String registrationNumber) {
        super("Vehicle already exists with registration number: " + registrationNumber);
    }
}
