package com.vishal.fleet.vehicle.repository;

import com.vishal.fleet.vehicle.entity.VehicleEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VehicleRepository extends
        JpaRepository<VehicleEntity, UUID>,
        JpaSpecificationExecutor<VehicleEntity> {

    boolean existsByRegistrationNumberIgnoreCase(String registrationNumber);

    List<VehicleEntity> findAllByOrderByCreatedAtAsc();

    @EntityGraph(attributePaths = "driver")
    Page<VehicleEntity> findAll(Specification<VehicleEntity> specification, Pageable pageable);

    @EntityGraph(attributePaths = "driver")
    Optional<VehicleEntity> findById(UUID id);
}
