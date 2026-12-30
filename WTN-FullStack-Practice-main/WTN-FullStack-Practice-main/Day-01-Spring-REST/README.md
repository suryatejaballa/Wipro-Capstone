# Day-01: Spring REST API Fundamentals

**Student:** Raghavendra  
**Topics:** Spring REST, HTTP Methods (`GET`, `POST`, `PUT`, `DELETE`), REST Architecture  

## Exercises Completed
- **Exercise 1:** Created a Spring Boot Student Management REST application with:
  - `Student` model (`studentId`, `studentName`, `department`, `email`, `marks`)
  - `StudentController` implementing:
    - `GET /students`
    - `GET /students/{id}`
    - `POST /students`
    - `PUT /students/{id}`
    - `DELETE /students/{id}`
- **Exercise 2:** Verified all CRUD endpoints using HTTP requests and included a ready-to-import Postman collection (`postman_collection.json`).

## Sample Seed Data
| studentId | studentName | department | email | marks |
|---|---|---|---|---|
| 1 | Raghavendra | CSE | raghavendra@example.edu | 92.0 |
| 2 | Ram | CSE | ram@example.edu | 88.0 |
| 3 | Sita | ECE | sita@example.edu | 95.0 |
| 4 | Laxman | IT | laxman@example.edu | 84.0 |
| 5 | Roy | MECH | roy@example.edu | 79.0 |
| 6 | Sunny | ECE | sunny@example.edu | 91.0 |

## How to Run
```bash
mvn spring-boot:run
```
Base URL: `http://localhost:8080/students`

## Output Screenshots
- `screenshots/crud-output.png` — Live execution output of all 5 REST endpoints (`GET`, `GET/{id}`, `POST`, `PUT`, `DELETE`) and final verification.
