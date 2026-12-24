package com.vishal.fleet.vehicle.service;

import com.vishal.fleet.vehicle.config.VehicleProperties;
import com.vishal.fleet.vehicle.dto.CreateVehicleRequest;
import com.vishal.fleet.vehicle.dto.VehicleResponse;
import com.vishal.fleet.vehicle.dto.VehicleStatusResponse;
import com.vishal.fleet.vehicle.entity.VehicleEntity;
import com.vishal.fleet.vehicle.exception.DuplicateVehicleRegistrationException;
import com.vishal.fleet.vehicle.exception.VehicleNotFoundException;
import com.vishal.fleet.vehicle.model.Vehicle;
import com.vishal.fleet.vehicle.repository.VehicleRepository;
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
    private final VehicleRepository vehicleRepository;

    private final Map<UUID, Vehicle> vehicles = new ConcurrentHashMap<>();

    public VehicleService(Clock clock, VehicleProperties properties, VehicleRepository vehicleRepository) {
        this.clock = clock;
        this.properties = properties;
        this.vehicleRepository = vehicleRepository;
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
        if (vehicleRepository.existsByRegistrationNumberIgnoreCase(request.registrationNumber())) {
            throw new DuplicateVehicleRegistrationException(request.registrationNumber());
        }

        if (vehicleRepository.count() >= properties.maxVehicles()) {
            throw new IllegalStateException("Maximum vehicle limit reached: " + properties.maxVehicles());
        }

        VehicleEntity vehicle = new VehicleEntity(
                request.registrationNumber(),
                request.make(),
                request.model(),
                request.year(),
                request.type(),
                properties.defaultStatus(),
                Instant.now(clock)
        );

        VehicleEntity saved = vehicleRepository.save(vehicle);
        return toResponse(saved);
    }

    public List<VehicleResponse> listVehicles() {
        return vehicleRepository.findAllByOrderByCreatedAtAsc()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public VehicleResponse getVehicle(UUID id) {
        VehicleEntity vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException(id));

        return toResponse(vehicle);
    }

    private VehicleResponse toResponse(VehicleEntity vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getRegistrationNumber(),
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getYear(),
                vehicle.getType(),
                vehicle.getStatus(),
                vehicle.getCreatedAt()
        );
    }
}
