package com.vishal.fleet.vehicle.service;

import com.vishal.fleet.vehicle.config.VehicleProperties;
import com.vishal.fleet.vehicle.dto.CreateVehicleRequest;
import com.vishal.fleet.vehicle.dto.VehicleResponse;
import com.vishal.fleet.vehicle.dto.VehicleStatusResponse;
import com.vishal.fleet.vehicle.exception.DuplicateVehicleRegistrationException;
import com.vishal.fleet.vehicle.exception.VehicleNotFoundException;
import com.vishal.fleet.vehicle.model.Vehicle;
import com.vishal.fleet.vehicle.model.VehicleStatus;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class VehicleService {

    private static final Logger log = LoggerFactory.getLogger(VehicleService.class);
    private final Clock clock;
    private final VehicleProperties properties;

    private final Map<UUID, Vehicle> vehicles = new ConcurrentHashMap<>();

    public VehicleService(Clock clock, VehicleProperties properties) {
        this.clock = clock;
        this.properties = properties;
        log.info("VehicleService constructor called");
    }

    @PostConstruct
    public void init() {
        log.info("VehicleService initialised");
    }

    @PreDestroy
    public void shutdown() {
        log.info("VehicleService shutting down");
    }

    public VehicleStatusResponse getStatus() {
        return new VehicleStatusResponse("vehicle-service", "UP", Instant.now(clock));
    }

    public VehicleResponse createVehicle(CreateVehicleRequest request) {
        if (vehicles.size() >= properties.maxVehicles()){
            throw new IllegalStateException("Maximum vehicle limit reached: " + properties.maxVehicles());
        }
        boolean exists = vehicles.values().stream()
                .anyMatch(vehicle -> vehicle.registrationNumber()
                        .equalsIgnoreCase(request.registrationNumber()));

        if (exists) {
            throw new DuplicateVehicleRegistrationException(request.registrationNumber());
        }

        Vehicle vehicle = new Vehicle(
                UUID.randomUUID(),
                request.registrationNumber(),
                request.make(),
                request.model(),
                request.year(),
                request.type(),
                properties.defaultStatus(),
                Instant.now(clock)
        );

        vehicles.put(vehicle.id(), vehicle);
        log.info("Created vehicle {} with registration {}", vehicle.id(), vehicle.registrationNumber());
        return toResponse(vehicle);
    }

    public List<VehicleResponse> getVehicles() {
        return
                vehicles.values().stream()
                        .sorted(Comparator.comparing(Vehicle::createdAt))
                        .map(this::toResponse)
                        .toList();
    }

    public VehicleResponse getVehicle(UUID id) {
        Vehicle vehicle = vehicles.get(id);
        if (vehicle == null) {
            throw new VehicleNotFoundException(id);
        }
        return toResponse(vehicle);
    }

    private VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.id(),
                vehicle.registrationNumber(),
                vehicle.make(),
                vehicle.model(),
                vehicle.year(),
                vehicle.type(),
                vehicle.status(),
                vehicle.createdAt()
        );
    }
}
