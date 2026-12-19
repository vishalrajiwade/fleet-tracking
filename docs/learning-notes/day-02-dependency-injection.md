# Day 2: Dependency injection, beans, component scanning and auto-configuration

## What I built
- Added `VehicleService` with `@Service`.
- Added `VehicleStatusResponse` record DTO.
- Refactored `VehicleController` to use constructor injection.
- Added `TimeConfig` with a `Clock` bean using `@Configuration` and `@Bean`.
- Added lifecycle logging with `@PostConstruct` and `@PreDestroy`.

## Key concepts
- Inversion of Control means Spring manages object creation and lifecycle instead of developer code calling `new` everywhere.
- Dependency injection is how Spring supplies a bean's dependencies.
- A bean is an object managed by the Spring application context.
- `@RestController`, `@Service`, `@Repository` and `@Component` mark classes for component scanning.
- Constructor injection is preferred because dependencies are explicit, mandatory, can be final, and are easy to mock in tests.
- Singleton is the default bean scope: one instance per application context.
- Singleton services should be stateless or thread-safe.
- Auto-configuration creates default beans conditionally based on classpath, existing beans and properties.
- `@Bean` is used for JDK or third-party objects, such as `Clock`, or when bean creation needs custom logic.

## Failure observed
Removing `@Service` caused startup failure because `VehicleController` required a `VehicleService` bean that could not be found.

## Interview answers to remember
- Spring Boot does not replace Spring Framework IoC; it builds on it with starters and auto-configuration.
- If two beans of the same type exist, use `@Primary` or `@Qualifier`.
- `@PostConstruct` runs after dependency injection; `@PreDestroy` runs during graceful shutdown.
