# Day-05: Spring Testing and Mocking

**Student:** Raghavendra  
**Topics:** JUnit 5, Mockito (`@Mock`, `@InjectMocks`, `when()`, `thenReturn()`, `verify()`), `MockMvc` Integration Testing  

## Exercises Completed
- **Exercise 1 & 2:** JUnit 5 unit tests in `StudentServiceTest`:
  1. Student creation (`testCreateStudent`)
  2. Student retrieval (`testGetStudentById`, `testGetAllStudents`)
  3. Student not found (`testGetStudentNotFound`, `testDeleteStudentNotFound`)
  4. Student deletion (`testDeleteStudent`)
- **Exercise 3:** Mockito mocking with `@Mock`, `@InjectMocks`, `when()`, `thenReturn()`, and `verify()`.
- **Exercise 4:** Integration tests for REST endpoints using `MockMvc` in `StudentControllerIntegrationTest`.

## How to Run Tests
```bash
mvn test
```

## Output Screenshots
- `screenshots/test-results-output.png` — Live Maven Surefire execution summary showing all 10 JUnit 5, Mockito, and MockMvc tests passing.
