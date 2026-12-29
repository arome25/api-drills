# Step 4: Movies API

Validation. Built 28 December 2026.

## What it was meant to teach

- Never trust the client: check input at the edge, before your logic runs
- Simple rules are annotations on the request DTO; rules that need your data go in the service
- `@Valid` switches the checks on. Without it the annotations do nothing
- `@NotNull`, `@NotBlank`, `@Size`, `@Min` and `@Max`
- Bad input is the client's mistake, so it is a 400, never a 500

Lecture: [Baeldung on validation in Spring Boot](https://www.baeldung.com/spring-boot-bean-validation) and [Reflectoring on request body validation](https://reflectoring.io/bean-validation-with-spring-boot/).

The homework was to rebuild all the layers from an empty project without the old code open, and add validation with `spring-boot-starter-validation`. Custom error bodies (step 5) and custom validators were out of scope.

## What was built

| Method | Path | Success | Errors |
|---|---|---|---|
| GET | `/api/v1/movies` | 200, all movies | |
| GET | `/api/v1/movies/{id}` | 200 | 404 unknown ID, 400 if not a UUID |
| POST | `/api/v1/movies` | 201 with `Location` | 400 if a rule is broken |

```json
{"title": "Alien", "director": "Ridley Scott", "releaseYear": 1979, "durationMinutes": 117}
```

| Field | Rule | Annotations |
|---|---|---|
| title | required, not blank, at most 100 characters | `@NotBlank @Size(max=100)` |
| director | required, not blank | `@NotBlank` |
| releaseYear | required, 1888 to 2100 | `@NotNull @Min(1888) @Max(2100)` |
| durationMinutes | required, 1 to 600 | `@NotNull @Min(1) @Max(600)` |

- The rules are on `MovieCreationDto`, switched on by `@Valid` in `MovieController`
- `id` and `createdAt` are set by the service, and `createdAt` is never returned
- `Optional` is carried from the repository to the controller

The list endpoint goes beyond the homework.

## How it went

80 minutes of building. The sticking point was where to put the annotations; the answer was the request DTO, since that is what the controller receives. All the acceptance tests in the spec passed.

## Worth revisiting

- The lecture answer says `int` or `Integer` does not matter. It does: a missing `Integer` stays `null`, so `@NotNull` can reject it. An `int` cannot be `null`.
- A rule that belongs in the service is one that needs stored data, such as rejecting a movie with the same title and release year as an existing one. Different rules for create and update can stay on DTOs.
- Open question from the worksheet: when would a custom validator be used over the built-in ones?

Scans: [lecture and homework](docs/lecture-and-homework.pdf), [daily worksheet](docs/daily-worksheet.pdf)
