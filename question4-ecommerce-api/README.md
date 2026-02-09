# question4-ecommerce-api

Endpoints:

- GET `/products?page=0&size=10` - paginated list. Query params: `page`, `size`, `category`, `name`, `minPrice`, `maxPrice`.
- GET `/products/{id}` - get product by id.
- POST `/products` - create product (201 returned).
- PUT `/products/{id}` - replace product.
- PATCH `/products/{id}?stock=42` - update stock.
- DELETE `/products/{id}` - delete product (204).

Run:

```
cd question4-ecommerce-api
mvn spring-boot:run
```
