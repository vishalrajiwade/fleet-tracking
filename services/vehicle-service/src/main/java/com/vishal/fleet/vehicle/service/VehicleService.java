package com.vishal.fleet.vehicle.service;

import com.vishal.fleet.vehicle.config.VehicleProperties;
import com.vishal.fleet.vehicle.dto.CreateVehicleRequest;
import com.vishal.fleet.vehicle.dto.PageResponse;
import com.vishal.fleet.vehicle.dto.VehicleResponse;
import com.vishal.fleet.vehicle.dto.VehicleStatusResponse;
import com.vishal.fleet.vehicle.entity.DriverEntity;
import com.vishal.fleet.vehicle.entity.VehicleEntity;
import com.vishal.fleet.vehicle.exception.DuplicateVehicleRegistrationException;
import com.vishal.fleet.vehicle.exception.VehicleNotFoundException;
import com.vishal.fleet.vehicle.model.Vehicle;
import com.vishal.fleet.vehicle.model.VehicleStatus;
import com.vishal.fleet.vehicle.model.VehicleType;
import com.vishal.fleet.vehicle.repository.VehicleRepository;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.persistence.criteria.Predicate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Transactional(readOnly = true)
public class VehicleService {

    private static final Logger log = LoggerFactory.getLogger(VehicleService.class);
    private final Clock clock;
    private final VehicleProperties properties;
    private final VehicleRepository vehicleRepository;

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of(
            "createdAt",
            "updatedAt",
            "registrationNumber",
            "make",
            "model",
            "year"
    );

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

    @Transactional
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
                properties.defaultStatus()
        );

        VehicleEntity saved = vehicleRepository.save(vehicle);
        return toResponse(saved);
    }

    public PageResponse<VehicleResponse> listVehicles(
            VehicleStatus status,
            VehicleType type,
            String search,
            Pageable pageable
    ) {
        Pageable safePageable = sanitizePageable(pageable);

        Specification<VehicleEntity> specification =
                buildSpecification(status, type, search);

        Page<VehicleResponse> page = vehicleRepository
                .findAll(specification, safePageable)
                .map(this::toResponse);

        return PageResponse.from(page);
    }

    public VehicleResponse getVehicle(UUID id) {
        VehicleEntity vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException(id));

        return toResponse(vehicle);
    }

    private VehicleResponse toResponse(VehicleEntity vehicle) {
        DriverEntity driver = vehicle.getDriver();
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getRegistrationNumber(),
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getYear(),
                vehicle.getType(),
                vehicle.getStatus(),
                driver != null ? driver.getId() : null,
                driver != null ? driver.getName() : null,
                vehicle.getCreatedAt(),
                vehicle.getUpdatedAt()
        );
    }

    private Pageable sanitizePageable(Pageable pageable) {
        int page = Math.max(pageable.getPageNumber(), 0);
        int size = Math.min(Math.max(pageable.getPageSize(), 1), 100);

        Sort sort = pageable.getSort().isSorted()
                ? pageable.getSort()
                : Sort.by(Sort.Direction.DESC, "createdAt");

        for (Sort.Order order : sort){
            if(!ALLOWED_SORT_FIELDS.contains(order.getProperty())){
                throw new IllegalArgumentException("Invalid sort field: " + order.getProperty());
            }
        }

        return PageRequest.of(page, size, sort);
    }

    private Specification<VehicleEntity> buildSpecification(
            VehicleStatus status,
            VehicleType type,
            String search
    ) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (status != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), status));
            }

            if (type != null) {
                predicates.add(criteriaBuilder.equal(root.get("type"), type));
            }

            if (search != null && !search.isBlank()) {
                String pattern = "%" + search.trim().toLowerCase() + "%";

                Predicate registrationMatches = criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("registrationNumber")),
                        pattern
                );

                Predicate makeMatches = criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("make")),
                        pattern
                );

                Predicate modelMatches = criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("model")),
                        pattern
                );

                predicates.add(criteriaBuilder.or(
                        registrationMatches,
                        makeMatches,
                        modelMatches
                ));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
