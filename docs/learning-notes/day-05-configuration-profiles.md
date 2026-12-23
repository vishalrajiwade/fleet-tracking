# Day 5: Configuration, profiles, properties and environment variables

## What I built
- Updated `application.properties` with environment-aware port configuration.
- Added `application-dev.properties` and `application-prod.properties`.
- Created typed `VehicleProperties` using `@ConfigurationProperties`.
- Enabled `@ConfigurationPropertiesScan`.
- Used configured default vehicle status and maximum vehicle limit in the service.
- Verified dev profile, Actuator env output and `SERVER_PORT` override.

## Key concepts
- Externalised configuration lets the same jar run in local, Docker, Kubernetes and AWS environments without code changes.
- Configuration precedence: command line arguments override environment variables, profile properties, base properties and code defaults.
- Spring profiles allow environment-specific configuration such as dev, test and prod.
- Dev can be verbose; prod should be safer, quieter and expose fewer Actuator endpoints.
- `@ConfigurationProperties` groups related settings into a typed, validated object.
- Invalid configuration should fail fast at startup.
- Secrets should come from environment variables, Kubernetes Secrets or secret managers, never from Git.

## Failures observed
- `fleet.vehicle.max-vehicles=-1` failed startup because of `@Min(1)` validation.
- `fleet.vehicle.default-status=UNKNOWN` failed startup because UNKNOWN is not a valid `VehicleStatus` enum value.