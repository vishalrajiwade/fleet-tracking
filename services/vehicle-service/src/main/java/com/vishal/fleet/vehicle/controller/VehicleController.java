package com.vishal.fleet.vehicle.controller;

import java.util.Map;

import com.vishal.fleet.vehicle.dto.VehicleStatusResponse;
import com.vishal.fleet.vehicle.service.VehicleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService){
        this.vehicleService = vehicleService;
    }

    @GetMapping("/ping")
    public VehicleStatusResponse ping(){
        return vehicleService.getStatus();
    }
}