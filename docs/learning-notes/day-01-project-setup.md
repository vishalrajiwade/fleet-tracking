# Day 1: Project setup, Maven, Spring Initializr and application structure

## What I built
- Generated `vehicle-service` with Java 21 and Spring Boot 4.2.1.
- Added WebMVC, Validation, Actuator and DevTools starters.
- Created layered packages: controller, service, repository, entity, dto, config, exception.
- Built `GET /api/v1/vehicles/ping`.
- Verified `GET /actuator/health`.
- Initialised the monorepo and pushed it to GitHub.

## Key concepts
- A starter bundles related dependencies that are known to work together.
- Dependency versions come from the parent POM dependency management, so starter dependencies usually have no version tag.
- `@SpringBootApplication` combines `@SpringBootConfiguration`, `@EnableAutoConfiguration` and `@ComponentScan`.
- Component scanning starts from the main application class package and includes sub-packages.
- Externalised configuration lets the same jar run with different settings in local, Docker, Kubernetes and AWS environments.
- Invalid configuration, such as `server.port=abc`, fails fast during binding because the value cannot convert to Integer.

## Interview answers to remember
- Spring Boot does not remove dependency management; it centralises compatible versions in the parent POM.
- A controller outside the component-scan package tree will not be registered automatically.
- Actuator health, liveness and readiness become important for Kubernetes probes later.

## Environment notes
- MacBook Air M1, IntelliJ IDEA 2025.1.2 Community Edition.
- Use JDK 21 for Maven, IntelliJ importer, runner and project SDK.
- In IntelliJ, use Bundled Maven 3 for import; the Maven Wrapper works in terminal and CI.
