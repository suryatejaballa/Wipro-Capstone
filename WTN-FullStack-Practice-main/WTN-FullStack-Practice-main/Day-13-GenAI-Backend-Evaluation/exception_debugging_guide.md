# Exercise 2: Spring Boot Exception Explanation & Debugging Guide

## Example Exception: `LazyInitializationException`
```text
org.hibernate.LazyInitializationException: failed to lazily initialize a collection of role:
com.wtn.jpaadv.entity.Student.courses: could not initialize proxy - no Session
```

### Root Cause
Hibernate lazily loads `@ManyToMany` / `@OneToMany` collections by default. Accessing `student.getCourses()` **after** the `@Transactional` Hibernate `Session` has closed (e.g., during Jackson JSON serialization in a controller when `spring.jpa.open-in-view=false`) throws `LazyInitializationException`.

### Debugging Steps
1. Inspect the stack trace to identify the exact entity field and controller/serializer method triggering access.
2. Check whether `spring.jpa.open-in-view` is disabled or the call happens outside a `@Transactional` boundary.
3. Verify the generated SQL using `spring.jpa.show-sql=true` to see whether a join fetch occurred.
4. Confirm you are not serializing cyclic JPA entities directly without DTOs or `@JsonIgnore`.

### Recommended Fixes
- Use a JPQL `JOIN FETCH` query (`SELECT DISTINCT s FROM Student s LEFT JOIN FETCH s.courses`).
- Or map entities to DTOs inside a `@Transactional(readOnly = true)` service method.
- Avoid `FetchType.EAGER` globally to prevent N+1 query performance issues.
