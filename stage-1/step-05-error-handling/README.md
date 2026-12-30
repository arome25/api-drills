# Step 5: Events API

Error handling. Built 29 December 2026.

## What it was meant to teach

- A problem detail is a standard JSON shape for errors (RFC 9457): type, title, status, detail and instance, plus your own fields
- `@RestControllerAdvice` holds the handlers for all controllers, and `@ExceptionHandler` names the exception a method handles
- Extending `ResponseEntityExceptionHandler` gives Spring's own errors the same shape
- The service throws an exception named after the problem and knows nothing about status codes
- Say what the client can fix. Never send stack traces or class names, and log the details of a 500 on the server

Lecture: [Spring reference on error responses](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-ann-rest-exceptions.html) and [Baeldung on ProblemDetail](https://www.baeldung.com/spring-boot-return-errors-problemdetail).

The homework was to rebuild steps 1 to 4 from an empty project without the old code open, and return every error as a clear problem detail. Custom validators and translated messages were out of scope.

## What was built

| Method | Path | Success | Errors |
|---|---|---|---|
| GET | `/api/v1/events` | 200, all events | |
| GET | `/api/v1/events/{id}` | 200 | 404 unknown ID, 400 if not a UUID |
| POST | `/api/v1/events` | 201 with `Location` | 400 if a rule is broken or the JSON is invalid |

```json
{"name": "Meetup", "location": "Hall", "date": "2027-05-01", "capacity": 20}
```

| Field | Rule | Annotations |
|---|---|---|
| name | required, not blank, at most 100 characters | `@NotBlank @Size(min=1, max=100)` |
| location | required, not blank | `@NotBlank` |
| date | required, in the future | `@NotNull @Future` |
| capacity | required, 1 to 500 | `@NotNull @Min(1) @Max(500)` |

Errors are sent as `application/problem+json`. A broken rule adds an `errors` object naming each bad field:

```json
{
  "title": "Bad Request",
  "status": 400,
  "detail": "Invalid request content.",
  "errors": {"capacity": "must be greater than or equal to 1"}
}
```

- `EventExceptionHandler` handles all errors
- `EventService` throws `EventNotFoundException`, which becomes a 404 naming the ID
- Anything unexpected is logged and returns a 500 with a generic message
- The repository uses a `ConcurrentHashMap`, lost on restart, and returns `Optional` for a single lookup

The list endpoint goes beyond the homework.

## How it went

155 minutes of building. The hard part was the custom error handling, above all listing each invalid field. It was solved with hints, and needs more practice. All the acceptance tests in the spec passed.

## Worth revisiting

- The worksheet says nothing would break without the handler. An unknown ID would then be a 500, because nothing else maps `EventNotFoundException` to 404.
- The worksheet says problem details must be enabled in the properties. Not here: extending `ResponseEntityExceptionHandler` already produces them for Spring's own errors.
- An exception thrown in the service is not handled by the controller. It passes through it, and Spring calls the advice. A `@Valid` failure happens before the controller method runs, not in the service.
- A service throws rather than returning a status code so that it does not depend on HTTP.
- `date` is a `java.util.Date`, so `2027-05-01` comes back as `2027-05-01T00:00:00.000Z`. `LocalDate` would keep it a date.
- A blank `name` breaks both `@NotBlank` and `@Size`, but `errors` keeps only one message per field. `min=1` adds nothing to `@NotBlank`.
- `@Valid` on the `id` path variable does nothing.
- `getEventById` in the service can be a single `map(...).orElseThrow(...)`.
- Open questions from the worksheet: how do several handlers fit in one class, and how are a generic 500 and custom fields added? The code now does both.

Scans: [lecture and homework](docs/lecture-and-homework.pdf), [daily worksheet](docs/daily-worksheet.pdf)
