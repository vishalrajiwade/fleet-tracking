package com.vishal.fleet.vehicle.entity;

import com.vishal.fleet.vehicle.model.VehicleStatus;
import com.vishal.fleet.vehicle.model.VehicleType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "vehicles")
@Getter
public class VehicleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 20)
    private String registrationNumber;

    @Column(nullable = false, length = 50)
    private String make;

    @Column(nullable = false, length = 50)
    private String model;

    @Column(nullable = false)
    private int year;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private VehicleType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private VehicleStatus status;

    @Column(nullable = false)
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "driver_id")
    private DriverEntity driver;

    protected VehicleEntity() {
    }
    public VehicleEntity(
            String registrationNumber,
            String make,
            String model,
            int year,
            VehicleType type,
            VehicleStatus status,
            Instant createdAt
    ) {
        this.registrationNumber = registrationNumber;
        this.make = make;
        this.model = model;
        this.year = year;
        this.type = type;
        this.status = status;
        this.createdAt = createdAt;
    }

    public void assignDriver(DriverEntity driver) {
        this.driver = driver;
    }
}
