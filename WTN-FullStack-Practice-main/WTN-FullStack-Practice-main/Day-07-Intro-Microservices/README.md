# Day-07: Introduction to Microservices

**Student:** Raghavendra  

## Exercise 1: Monolithic Application Modules
Single deployable Spring Boot app (`day07-monolith-app`) containing:
- `com.wtn.monolith.student` (`/api/students`, `/api/students/{id}/summary`)
- `com.wtn.monolith.course` (`/api/courses`)
- `com.wtn.monolith.marks` (`/api/marks`, `/api/marks/student/{studentId}`)
- `com.wtn.monolith.department` (`/api/departments`)

## Exercise 2: Dependencies Between Modules
- `StudentController` directly injects `DepartmentController`, `CourseController`, and `MarksController`.
- `Marks` references `studentId` and `courseId`.
- `Course` references `department`.
- All 4 modules share one JVM, one deployment artifact, and one database.

## Exercise 3: Monolithic Architecture Diagram
```mermaid
flowchart TB
    Client["Client (Browser / Postman)"] --> App["Monolithic Spring Boot App (Port 8080)"]
    subgraph App["Monolithic Spring Boot App"]
        S["Student Module"] --> D["Department Module"]
        S --> C["Course Module"]
        S --> M["Marks Module"]
        M --> C
    end
    App --> DB[("Single Shared Database (studentdb)")]
```

## Exercise 4: Monolithic vs Microservices Comparison
| Feature | Monolithic Architecture | Microservices Architecture |
|---|---|---|
| Deployment | Single JAR/WAR unit | Independent deployable services |
| Database | Shared single database | Database per service |
| Scaling | Scale entire application | Scale hot services independently |
| Fault Isolation | One failure can crash entire app | Isolated failures + circuit breakers |
| Communication | In-process method calls | HTTP/REST (OpenFeign) or Events (Kafka) |
| Team Ownership | Coupled codebase & release cycle | Independent teams & CI/CD pipelines |
| Complexity | Low initially, grows over time | Higher ops complexity (Discovery, Gateway) |

## Output Screenshots
- `screenshots/monolith-output.png` — Live module endpoints + aggregated `/api/students/1/summary`.
- `screenshots/monolith-architecture.png` — Architecture diagram & Monolith vs Microservices comparison.
