# Mini Project — End-to-End Student Management Full-Stack App

**Student:** Raghavendra  
**Frontend:** React 18 + Vite (`frontend/`)  
**Backend:** Spring Boot 3.3.1 + Spring Security + HS256 JWT + RBAC (`student-service/`) + Microservices (`course-service/`, `marks-service/`, `api-gateway/`, `eureka-server/`)  
**Database:** H2 in-memory (standalone) + MySQL 8 schema (`database/mini_project_mysql_schema.sql`)  
**Documentation:** `documentation/README.md`  

## Output Screenshots
- `screenshots/mini-project-jwt-rbac-output.png` — Live `401 Unauthorized`, HS256 JWT Login, `403 Forbidden` (Student deleting), `200`/`201` (Admin & Faculty RBAC)
- `screenshots/mini-project-login-ui.png` — Live Mini Project React Login Page
- `screenshots/mini-project-dashboard-ui.png` — Live Mini Project React Authenticated Dashboard (`ADMIN`: Raghavendra)
