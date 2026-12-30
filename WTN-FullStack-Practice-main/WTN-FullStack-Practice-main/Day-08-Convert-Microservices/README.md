# Day-08: Convert Monolith into Microservices

**Student:** Raghavendra  

## Three Independent Spring Boot Applications
| Service | Folder | Port | Separate DB | Endpoints |
|---|---|---|---|---|
| Student Service | `student-service/` | `8081` | `student_db` | `GET /api/students`, `GET /api/students/{id}` |
| Course Service | `course-service/` | `8082` | `course_db` | `GET /api/courses`, `GET /api/courses/{id}` |
| Marks Service | `marks-service/` | `8083` | `marks_db` | `GET /api/marks`, `GET /api/marks/student/{id}` |

Each service has its own `pom.xml`, controller, service class, JPA repository, and independent database schema.

## Output Screenshots
- `screenshots/microservices-output.png` — Live responses from all 3 independent microservices running simultaneously on ports 8081, 8082, and 8083.
