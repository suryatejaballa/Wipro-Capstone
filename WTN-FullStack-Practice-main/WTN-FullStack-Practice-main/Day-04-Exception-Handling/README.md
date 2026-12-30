# Day-04: Exception Handling and REST API Validation

**Student:** Raghavendra  
**Topics:** Custom Exceptions, `@ControllerAdvice`, `@ExceptionHandler`, `@Valid`, Bean Validation  

## Exercises Completed
- **Exercise 1 — Custom Exceptions:**
  - `StudentNotFoundException` (HTTP `404 Not Found`)
  - `DuplicateStudentException` (HTTP `409 Conflict`)
  - `InvalidMarksException` (HTTP `400 Bad Request`)
- **Exercise 2 — Global Exception Handling:**
  - `GlobalExceptionHandler` using `@ControllerAdvice` and `@ExceptionHandler` returning structured `ErrorResponse`.
- **Exercise 3 — Validation:**
  - `@NotBlank` — Student name and department cannot be empty
  - `@Email` — Email must be valid
  - `@Min(0)` & `@Max(100)` — Marks must be between 0 and 100
  - Applied with `@Valid` in `StudentController`.

## Output Screenshots
- `screenshots/exception-validation-output.png` — Live responses for valid POST, `StudentNotFoundException` (404), `DuplicateStudentException` (409), `InvalidMarksException` (400), and `@Valid` Bean Validation errors (400).
