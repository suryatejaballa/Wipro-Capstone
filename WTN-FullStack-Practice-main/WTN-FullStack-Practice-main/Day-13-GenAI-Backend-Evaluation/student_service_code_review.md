# Exercise 4: GenAI Code Review of `StudentService`

## Findings & Improvements

| Severity | Area | Finding | Suggested Improvement |
|---|---|---|---|
| High | Validation & Integrity | `createStudent()` saves without checking duplicate email | Check `repository.existsByEmail(...)` and throw `DuplicateStudentException` |
| Medium | Transaction Management | Missing `@Transactional` / `@Transactional(readOnly = true)` annotations | Annotate read methods with `@Transactional(readOnly = true)` and write methods with `@Transactional` |
| Medium | API Contract | Returning JPA entities directly exposes DB schema & risks circular JSON | Return immutable `StudentResponseDto` / Java `record` |
| Low | Logging | No structured logging on create/delete mutations | Add SLF4J `log.info(...)` for auditability |
| Low | Pagination | `getAllStudents()` loads entire table into memory | Provide `Page<StudentDto> getAllStudents(Pageable pageable)` |
| Low | Null Safety | `deleteStudent()` performs `existsById` + `deleteById` (2 queries) | Fetch or handle `EmptyResultDataAccessException` cleanly inside one transaction |
