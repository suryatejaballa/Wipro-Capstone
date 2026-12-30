# Day-03: Spring Data JPA Advanced Operations

**Student:** Raghavendra  
**Topics:** Pagination & Sorting, Entity Relationships (1:1, 1:N, M:N), Custom JPQL Queries  

## Exercises Completed
- **Exercise 1 — Pagination & Sorting:**
  - `GET /students/page?page=0&size=3&sortBy=studentName&direction=asc`
  - `GET /students/sort/name`
  - `GET /students/sort/marks?direction=desc`
  - `GET /students/department/{dept}`
- **Exercise 2 — Entity Relationships:**
  - **One-to-One:** `Student` ↔ `Address`
  - **One-to-Many / Many-to-One:** `Department` ↔ `Student`
  - **Many-to-Many:** `Student` ↔ `Course` (join table `student_courses`)
- **Exercise 3 — Custom JPQL Queries:**
  - `GET /students/jpql/department/{dept}`
  - `GET /students/jpql/top-scorers?minMarks=90`
  - `GET /students/jpql/course?name=Spring%20Boot`
  - `GET /students/jpql/department-summary`

## Output Screenshots
- `screenshots/jpa-advanced-output.png` — Live output of pagination, sorting, entity relationships, and custom JPQL query results.
