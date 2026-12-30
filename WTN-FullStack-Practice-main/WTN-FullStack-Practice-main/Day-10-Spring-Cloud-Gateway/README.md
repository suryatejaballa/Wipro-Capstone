# Day-10: Spring Cloud Gateway

**Student:** Raghavendra  

## Routes Configured (`application.yml`)
| Path Predicate | Target Service (via Eureka LoadBalancer) |
|---|---|
| `/api/students/**` | `lb://STUDENT-SERVICE` |
| `/api/courses/**` | `lb://COURSE-SERVICE` |
| `/api/marks/**` | `lb://MARKS-SERVICE` |

## Direct Service Access vs API Gateway Access
| Aspect | Direct Access (`:8081`, `:8082`, `:8083`) | API Gateway (`:8080`) |
|---|---|---|
| Entry Point | Clients must know every host & port | Single unified entry point (`localhost:8090`) |
| Service Discovery | Hardcoded ports break when instances scale | Dynamic routing via `lb://` + Eureka |
| Cross-Cutting Concerns | Duplicated per microservice | Centralized auth, CORS, logging, rate limiting |

## Output Screenshots
- `screenshots/gateway-output.png` — Live responses routed through `http://localhost:8080/api/...` and discovery-locator routes (`/course-service/api/courses`).
