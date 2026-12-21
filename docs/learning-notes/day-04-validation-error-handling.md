# Day 4: Validation, global exception handling and error responses

## What I built
- Added Bean Validation annotations to `CreateVehicleRequest`.
- Added `@Valid` in the controller to trigger validation.
- Added duplicate registration check in the service.
- Created `VehicleNotFoundException` and `DuplicateVehicleRegistrationException`.
- Created `ApiError` response DTO.
- Created `GlobalExceptionHandler` with `@RestControllerAdvice`.

## Key concepts
- Validation annotations declare rules; `@Valid` triggers validation at the API boundary.
- `@NotBlank` is for strings and rejects null, empty and whitespace-only values.
- `@NotNull` rejects null for objects such as enums.
- `@NotEmpty` rejects null or empty values, but a string of spaces can pass.
- Duplicate registration returns 409 Conflict because the request is well-formed but conflicts with existing state.
- Global exception handling keeps controllers and services clean and gives consistent error responses.
- Error responses should not leak stack traces or internal class names.
- Validation belongs in multiple layers: DTO boundary, service business rules and database constraints.

## Error responses verified
- Validation failure: 400 with fieldErrors.
- Duplicate registration: 409 Conflict.
- Unknown vehicle: 404 Not Found.
- Invalid UUID: 400 Bad Request.
- Malformed JSON: 400 Bad Request.