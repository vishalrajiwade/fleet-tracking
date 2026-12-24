package com.vishal.fleet.vehicle.repository;

import com.vishal.fleet.vehicle.entity.DriverEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface DriverRepository extends JpaRepository<DriverEntity, UUID> {
    boolean existsByLicenceNumberIgnoreCase(String licenceNumber);
}
