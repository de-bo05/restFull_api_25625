# bonus-userprofile-api

Endpoints (wrapped in `ApiResponse`):

- GET `/users` - list users. Query params: `username`, `email`.
- GET `/users/{id}` - get user by id.
- POST `/users` - create user (201 returned).
- PUT `/users/{id}` - replace user.
- PATCH `/users/{id}?bio=...` - update bio.
- DELETE `/users/{id}` - delete user.

Sample response wrapper:

```
{ "status":200, "message":"OK", "data": { ... } }
```

Run:

```
cd bonus-userprofile-api
mvn spring-boot:run
```
