# question5-task-api

Endpoints:

- GET `/tasks` - list tasks. Query params: `completed` (true/false), `title` (search by title).
- GET `/tasks/{id}` - get task.
- POST `/tasks` - create task (201 returned).
- PUT `/tasks/{id}` - replace task.
- PATCH `/tasks/{id}/complete` - mark task completed.
- DELETE `/tasks/{id}` - delete task (204 on success).

Run:

```
cd question5-task-api
mvn spring-boot:run
```
