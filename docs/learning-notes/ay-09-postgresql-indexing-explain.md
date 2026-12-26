# Day 9: PostgreSQL essentials, indexing, EXPLAIN and query optimisation

## What I practised
- Created a temporary 100,000-row `vehicles_perf` table.
- Compared queries before and after creating composite index `(status, created_at desc)`.
- Used `EXPLAIN ANALYZE` to inspect scan type, cost, estimated rows, actual rows and execution time.
- Observed Seq Scan, Index Scan and Index Only Scan.
- Tested deep offset pagination and exact count cost.

## Observations
- Maintenance query before index used Seq Scan + Sort and removed 95,000 rows by filter.
- After composite index, maintenance query used Index Scan and execution time dropped from about 12.6 ms to 1.55 ms.
- Active newest-20 query dropped from about 34.15 ms to 0.391 ms after index because index provides status filter, created_at order and limit stops early.
- Index-only scan is possible when selected columns are in the index, though heap fetches may still occur for visibility checks.
- Deep offset `limit 20 offset 90000` still walked through 90,020 index entries and took about 29.27 ms.
- Exact count of active vehicles used Seq Scan and took about 35.29 ms, more than fetching newest 20.

## Key concepts
- Query planner chooses cheapest estimated plan using statistics.
- Seq Scan reads table pages and checks rows; Index Scan uses index to find row locations; Index Only Scan can avoid heap fetches when index contains needed columns and visibility allows.
- PostgreSQL may choose Seq Scan even if index exists when that is cheaper, especially for small tables or low-selectivity filters.
- Selectivity means how much a filter reduces rows.
- Composite index column order matters; leftmost prefix rule applies.
- `(status, created_at desc)` matches dashboard filter by status, sort by created_at desc, limit page size.
- `lower(make) like '%tata%'` is hard for B-tree because leading `%` prevents direct range lookup and function expression may not match normal index.
- `cost` is planner estimate in arbitrary units, not milliseconds.
- Estimated rows vs actual rows helps diagnose statistics/planner issues.
- Indexes cost disk space and slow writes because they must be maintained.
- MVCC keeps row versions for concurrent readers/writers; vacuum reclaims dead tuples.
- GIN/trigram helps contains/full-text search; GiST/PostGIS helps geospatial queries.