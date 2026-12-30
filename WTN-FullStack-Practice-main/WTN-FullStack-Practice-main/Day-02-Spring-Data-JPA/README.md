# Day-02: Spring Data JPA and Database Connectivity

**Student:** Raghavendra  
**Topics:** Spring Data JPA, `JpaRepository`, Custom Finder Methods, H2 & MySQL Connectivity  

## Exercises Completed
- **Exercise 1:** Connected Spring Boot to database `studentdb` using H2 in-memory DB (standalone default) + included ready-to-use MySQL 8 profile (`application-mysql.properties`) and SQL script (`database/mysql_setup.sql`).
  - Implemented `Student` `@Entity` mapped to `students` table.
  - Created `StudentRepository extends JpaRepository<Student, Long>`.
  - Implemented `save()`, `findAll()`, `findById()`, `deleteById()`.
- **Exercise 2:** Added custom repository methods:
  - `findByDepartment(String department)`
  - `findByStudentName(String studentName)`
  - `findByMarksGreaterThan(Double marks)`
- **Exercise 3:** Verified stored records via `/students/db-verify` (`SELECT * FROM students`) and H2 console (`/h2-console`). MySQL verification script provided in `database/mysql_setup.sql`.

## How to Run
**Standalone (H2 in-memory `studentdb`):**
```bash
mvn spring-boot:run
```
**MySQL 8.0 profile:**
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```
H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:studentdb`, User: `sa`, Password: empty)

## Output Screenshots
- `screenshots/jpa-crud-output.png` — Live output of JPA CRUD, custom finder methods (`findByDepartment`, `findByStudentName`, `findByMarksGreaterThan`), and SQL table verification.
