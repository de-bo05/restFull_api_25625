# question3-restaurant-api

Endpoints:

- GET `/menu` - list menu items. Query params: `name`, `available` (true/false), `minPrice`, `maxPrice`.
- GET `/menu/{id}` - get item by id.
- POST `/menu` - create item (201 returned).
- PUT `/menu/{id}` - replace item.
- PATCH `/menu/{id}?available=true` - update availability.
- DELETE `/menu/{id}` - delete item (204 on success).

Run:

```
cd question3-restaurant-api
mvn spring-boot:run
```
