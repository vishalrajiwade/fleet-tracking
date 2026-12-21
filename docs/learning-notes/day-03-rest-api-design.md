# Day 3: REST API design, controllers, request and response DTOs

## What I built
- `POST /api/v1/vehicles` to create a vehicle.
- `GET /api/v1/vehicles` to list vehicles.
- `GET /api/v1/vehicles/{id}` to get one vehicle.
- `CreateVehicleRequest` and `VehicleResponse` DTOs.
- `VehicleType` and `VehicleStatus` enums.
- In-memory storage with `ConcurrentHashMap` until JPA and PostgreSQL topics.

## Key concepts
- REST URLs name resources, not actions: `/api/v1/vehicles`, not `/api/v1/createVehicle`.
- HTTP methods express the operation: POST creates, GET reads.
- Request DTO contains only fields the client may send.
- Response DTO contains fields the API returns, including server-generated id, status and createdAt.
- `201 Created` should include the created resource and a `Location` header.
- `@PathVariable` extracts values from the URL path.
- `@RequestParam` extracts query string values for filtering, search and pagination.
- `@RequestBody` converts JSON into a DTO using Jackson.
- `400 Bad Request` means malformed or invalid request data.
- `404 Not Found` means a well-formed request for a resource that does not exist.
- Idempotent means repeating the same request has the same effect as doing it once. POST create is generally not idempotent.

## Curl pattern
```bash
curl -i -X POST http://localhost:8080/api/v1/vehicles \
  -H "Content-Type: application/json" \
  -d '{
    "registrationNumber": "MH-12-AB-4581",
    "make": "Tata",
    "model": "Prima",
    "year": 2024,
    "type": "TRUCK"
  }'
```
## Failures observed
- Invalid enum value returned 400.
- Malformed JSON returned 400.
- Invalid UUID path variable returned 400.
- Valid but unknown UUID returned 404.
