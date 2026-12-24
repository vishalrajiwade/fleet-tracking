# Day 6: Spring Data JPA, entities, repositories and relationships

## What I built
- Started PostgreSQL 17 in Docker with a named volume.
- Added Spring Data JPA and PostgreSQL JDBC driver dependencies.
- Configured data source properties with environment-variable placeholders.
- Created `VehicleEntity` and `DriverEntity`.
- Added `@ManyToOne` from vehicle to driver and `@OneToMany` from driver to vehicles.
- Created `VehicleRepository` and `DriverRepository` using Spring Data JPA.
- Refactored `VehicleService` from in-memory map to repository persistence.
- Verified vehicle data survives application restart.
- Verified duplicate registration still returns 409 Conflict.

## Key concepts
- JPA is the specification, Hibernate is the ORM implementation, and Spring Data JPA is the repository abstraction.
- `@Entity` maps a Java class to a database table.
- JPA needs a no-argument constructor because Hibernate instantiates entities reflectively when loading rows.
- `@Enumerated(EnumType.STRING)` stores readable, stable enum values.
- `JpaRepository` provides CRUD methods; derived query methods are generated from method names.
- `VehicleEntity` owns the `driver_id` foreign key through `@ManyToOne`.
- Entities are for persistence; DTOs are for API contracts.
- `ddl-auto=update` is convenient in dev but risky in production; production should use migrations and `validate`.
- Service duplicate checks give clean errors, while database unique constraints guarantee correctness under concurrency.

## Docker notes
- Docker flags such as `-e`, `-p`, `-v` and `-d` are generic.
- Environment variable names, default port and data path come from the official image documentation.
- PostgreSQL default port is 5432 and data path is `/var/lib/postgresql/data`.