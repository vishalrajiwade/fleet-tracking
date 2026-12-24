package com.vishal.fleet.vehicle.controller;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.vishal.fleet.vehicle.dto.CreateVehicleRequest;
import com.vishal.fleet.vehicle.dto.VehicleResponse;
import com.vishal.fleet.vehicle.dto.VehicleStatusResponse;
import com.vishal.fleet.vehicle.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public ResponseEntity<VehicleResponse> createVehicle(@Valid @RequestBody CreateVehicleRequest request) {
        VehicleResponse created = vehicleService.createVehicle(request);
        URI location = URI.create("/api/v1/vehicles/" + created.id());
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping
    public List<VehicleResponse> getVehicles() {
        return vehicleService.listVehicles();
    }

    @GetMapping("/{id}")
    public VehicleResponse getVehicle(@PathVariable UUID id) {
        return vehicleService.getVehicle(id);
    }
}