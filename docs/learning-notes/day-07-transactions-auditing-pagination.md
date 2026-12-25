# Day 7: Transactions, auditing, pagination, sorting and filtering

## What I built
- Added service-layer `@Transactional(readOnly = true)` with write transaction for create.
- Enabled JPA auditing with `@EnableJpaAuditing`.
- Added `@CreatedDate` and `@LastModifiedDate` to vehicle and driver entities.
- Backfilled existing `updated_at` values before applying NOT NULL.
- Added `PageResponse<T>` DTO for stable pagination metadata.
- Added Specification-based filtering by status, type and search text.
- Added pagination with page size cap and sort field allow-list.
- Verified pagination metadata, Tata search filter and invalid sort 400 response.

## Key concepts
- Transaction boundary belongs at service layer because business operations may span multiple repositories.
- Read-only transactions signal no modifications and can reduce overhead.
- JPA auditing automatically manages created and updated timestamps.
- Filtering defines dataset, sorting defines order, pagination slices the ordered dataset.
- `limit = size`, `offset = page * size`.
- Count query uses same filters to calculate total elements and pages.
- Specification builds dynamic predicates for optional filters.
- Page size cap and sort allow-list protect API performance and contract.
- Adding NOT NULL column to existing data requires add nullable, backfill, then set NOT NULL.
- Offset pagination suits dashboards; cursor pagination suits feeds and infinite scroll.

## Database inspection
- Interactive psql: `docker exec -it fleet-postgres psql -U fleet_user -d fleet_tracking`
- GUI tools such as DBeaver connect to `localhost:5432` because Docker maps the port.