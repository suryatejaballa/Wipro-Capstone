# Day-09: Netflix OSS and Spring Cloud (Eureka, OpenFeign & LoadBalancer)

**Student:** Raghavendra  

## Exercises Completed
1. Created **Eureka Discovery Server** (`eureka-server/`, port `8761`).
2. Registered `STUDENT-SERVICE` (`8081`).
3. Registered `COURSE-SERVICE` (`8082`).
4. Registered `MARKS-SERVICE` (`8083`).
5. Verified all 3 registered services on the Eureka Dashboard (`http://localhost:8761`).
6. Implemented service-to-service communication in `STUDENT-SERVICE` using **OpenFeign** + **Spring Cloud LoadBalancer** (`GET /api/students/1/details`).

## Output Screenshots
- `screenshots/eureka-dashboard.png` — Live Eureka Dashboard showing `STUDENT-SERVICE`, `COURSE-SERVICE`, and `MARKS-SERVICE` registered as `UP`.
- `screenshots/openfeign-output.png` — Live OpenFeign + LoadBalancer aggregated response.
