# Step 1: Books API

Requests, responses and controllers. Built 26 December 2026.

## What it was meant to teach

The whole request and response cycle and nothing else:

- What `@RestController` does
- The difference between `@PathVariable` and `@RequestBody`
- Why return a `ResponseEntity` instead of the object itself
- `201 Created`, the `Location` header and `404 Not Found`

Lecture: [Building a RESTful Web Service](https://spring.io/guides/gs/rest-service), a [REST API video module](https://www.youtube.com/watch?v=31KTdfRH6nY) (0:49:44 to 1:33:12) and [MDN on 201 Created](https://developer.mozilla.org/docs/Web/HTTP/Reference/Status/201).

The homework was to create a book from a title and author, fetch it from the returned `Location`, and get a 404 for an unknown ID. Services, DTOs, validation and a database were left for later steps.

## What was built

| Method | Path | Success | Errors |
|---|---|---|---|
| GET | `/api/v1/books` | 200, all books (empty list if none) | |
| GET | `/api/v1/books/{id}` | 200 | 404 unknown ID, 400 if not a UUID |
| POST | `/api/v1/books` | 201 with `Location` | |

```json
{"title": "Dune", "author": "Frank Herbert"}
```

- `BookController` handles HTTP and creates the book's ID
- `BookRepository` keeps books in an `ArrayList`, lost on restart
- `CreateBookRequest` accepts only title and author, so a client cannot choose the ID
- `Book` is the stored record and the response

The list endpoint goes beyond the homework.

## How it went

54 minutes of building. Sticking points:

- **`ResponseEntity`:** solved from its documentation.
- **Comparing UUIDs:** `==` compares references, so it has to be `equals()`.
- **Endpoint never called:** the URL was passed to `@RestController`. It belongs in `@RequestMapping`.

No tests were written beyond the generated context-load test.

## Worth revisiting

- The lecture answer says `Location` holds a full URL. A relative one is also allowed, and is what this code sends.
- There is no validation: `{}` is accepted and stores a book with null fields.
- Open question from the worksheet: what is best practice with `ResponseEntity`?

Scans: [lecture and homework](docs/lecture-and-homework.pdf), [daily worksheet](docs/daily-worksheet.pdf)
