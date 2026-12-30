# Exercise 1: GenAI-Generated Sample REST API Test Cases

| TC-ID | Endpoint | Method | Payload / Params | Expected Status | Assertion |
|---|---|---|---|---|---|
| TC-01 | `/students` | `GET` | — | `200 OK` | Returns JSON array containing Raghavendra, Ram, Sita, Laxman, Roy, Sunny |
| TC-02 | `/students/1` | `GET` | `id=1` | `200 OK` | `studentName == "Raghavendra"`, `department == "CSE"`, `marks == 92.0` |
| TC-03 | `/students/999` | `GET` | `id=999` | `404 Not Found` | `error == "Student Not Found"` |
| TC-04 | `/students` | `POST` | `{studentName:"Kiran", department:"CSE", email:"kiran@example.edu", marks:87.5}` | `201 Created` | Generated ID returned |
| TC-05 | `/students` | `POST` | Duplicate email `raghavendra@example.edu` | `409 Conflict` | `error == "Duplicate Student"` |
| TC-06 | `/students` | `POST` | Empty name, invalid email, `marks=125` | `400 Bad Request` | `validationErrors` contains `studentName`, `email`, `marks` |
| TC-07 | `/students/1/marks` | `PATCH` | `{marks: 150}` | `400 Bad Request` | `error == "Invalid Marks"` |
| TC-08 | `/students/7` | `PUT` | Updated student JSON | `200 OK` | Updated fields persisted |
| TC-09 | `/students/7` | `DELETE` | `id=7` | `200 OK` | Deleted message returned; subsequent `GET` returns `404` |
| TC-10 | `/students/page?page=0&size=3&sortBy=studentName&direction=asc` | `GET` | Pagination params | `200 OK` | `content.length == 3`, `totalPages == 2`, first student is `Laxman` |
