# question1-library-api

Endpoints:

- GET `/books` - list all books. Query params: `title`, `author` (optional filters).
- GET `/books/{id}` - get book by id.
- POST `/books` - create book (JSON body). Returns 201 and created book.
- PUT `/books/{id}` - replace book.
- PATCH `/books/{id}?title=New` - update title only.
- DELETE `/books/{id}` - delete book (204 on success).

Sample POST request:

```
POST /books
{
  "title":"Domain-Driven Design",
  "author":"Eric Evans",
  "isbn":"9780321125217",
  "publishedYear":2003
}
```

Sample GET response:

```
[ { "id":1, "title":"Effective Java", "author":"Joshua Bloch", ... } ]
```

Run:

```
cd question1-library-api
mvn spring-boot:run
```
