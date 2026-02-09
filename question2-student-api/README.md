# question2-student-api

Endpoints:

- GET `/students` - list all students. Query params: `name`, `major` (optional filters).
- GET `/students/{id}` - get student by id.
- POST `/students` - create student (JSON body). Returns 201.
- PUT `/students/{id}` - replace student.
- PATCH `/students/{id}?major=...` - update major.
- DELETE `/students/{id}` - delete student (204 on success).

Run:

```
cd question2-student-api
mvn spring-boot:run
```
