# Day 10: Hibernate internals, lazy loading, N+1 and fetch strategies

## What changed
- Added driverId and driverName to VehicleResponse.
- Mapping vehicle to response accesses lazy driver association inside service transaction.
- Reproduced N+1: one vehicles query plus separate driver query per vehicle.
- Fixed vehicle list and get-by-id fetching with `@EntityGraph(attributePaths = "driver")`.
- Added Flyway V3 to remove duplicate `license_number` column and standardise on `licence_number`.

## Observations
- Before EntityGraph, list API generated one vehicles select and two drivers select-by-id queries for two vehicles.
- After EntityGraph, Hibernate generated one left join query for vehicles and drivers, plus pagination count query.
- Schema drift was found because drivers table had both `license_number` and `licence_number`; V3 cleans existing DB and is safe on fresh DB.

## Key concepts
- Persistence context is first-level cache for managed entities in a transaction.
- Entity states: transient, managed, detached, removed.
- Dirty checking detects managed entity changes and generates UPDATE on flush.
- Flush synchronises changes to database; commit ends transaction durably. Rollback can still happen after flush.
- Lazy loading uses proxy/reference and loads association on access.
- LazyInitializationException occurs when lazy association is accessed after session/transaction closes.
- N+1 means one query for parent list plus N queries for related data.
- EntityGraph defines per-query fetch plan without making association globally eager.
- Eager loading always fetches association, even when not needed.
- DTO projection is good for read-heavy list APIs where only selected columns are needed.
- Join fetching collections with pagination can cause duplicate rows or in-memory pagination.
- `spring.jpa.open-in-view=false` forces fetching decisions into service/repository layer.