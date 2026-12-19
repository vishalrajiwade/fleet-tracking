package com.vishal.fleet.vehicle.service;

import com.vishal.fleet.vehicle.dto.VehicleStatusResponse;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;

@Service
public class VehicleService {

    private static final Logger log = LoggerFactory.getLogger(VehicleService.class);
    private final Clock clock;

    public VehicleService(Clock clock) {
        this.clock = clock;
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
}
