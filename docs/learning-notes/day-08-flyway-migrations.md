# Day 8: Flyway database migrations

## What I built
- Added `spring-boot-starter-flyway` for Spring Boot 4 auto-configuration.
- Added `flyway-database-postgresql` for PostgreSQL support.
- Created `V1__create_drivers_and_vehicles.sql`.
- Created `V2__add_vehicle_indexes.sql`.
- Baselined existing local database at version 1.
- Verified fresh database runs V1 and V2 from scratch.
- Switched Hibernate to `ddl-auto=validate`.

## Key concepts
- A migration is a versioned script that changes database schema or reference data.
- Flyway runs migrations in order and records them in `flyway_schema_history`.
- History table stores version, description, checksum, installed time and success status.
- Applied migrations must not be edited; create a new version instead.
- Baseline adopts Flyway on an existing non-empty database by marking current schema as a version.
- Fresh empty database runs migrations from V1.
- Hibernate should validate schema after Flyway manages schema changes.
- Expand-and-contract makes risky schema changes safer during rolling deployments.
- Flyway is SQL-first; Liquibase is changelog/abstract.
- In Kubernetes, migrations must apply once, in order, consistently across environments despite multiple pods.

## Commands used
- Existing DB run: `SPRING_PROFILES_ACTIVE=dev ./mvnw spring-boot:run`
- Fresh DB check used a separate `fleet_tracking_fresh` database and `DB_URL` override.