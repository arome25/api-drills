# Step 3: Gym classes API

Request and response objects (DTOs). Built 27 December 2026.

## What it was meant to teach

- A request DTO lists what a client may send, a response DTO what it may see, and the model is what you store
- Keeping them apart lets stored data change without breaking clients, and stops private fields leaking
- Mapping between them happens in one place
- Records suit DTOs: they hold data, not rules

Lecture: [the DTO pattern](https://www.baeldung.com/java-dto-pattern), [what DTOs are](https://www.freecodecamp.org/news/what-are-dtos-java/) and [entity vs DTO](https://www.baeldung.com/java-entity-vs-dto).

The homework was a new project keeping step 2's layers, with three separate types and a `createdAt` field the client never sees. The server sets `id` and `createdAt` in the service, and looking up one class returns an `Optional`.

## What was built

| Method | Path | Success | Errors |
|---|---|---|---|
| GET | `/api/v1/classes` | 200, all classes | |
| GET | `/api/v1/classes/{id}` | 200 | 404 unknown ID, 400 if not a UUID |
| POST | `/api/v1/classes` | 201 with `Location` | |

```json
{"name": "Spin", "instructor": "Sam", "capacity": 20}
```

| Type | Fields |
|---|---|
| `GymClassCreationDTO` (request) | name, instructor, capacity |
| `GymClass` (stored) | id, name, instructor, capacity, createdAt |
| `GymClassDTO` (response) | id, name, instructor, capacity |

- `DtoMapper` does all the mapping, and the service calls it
- The repository stores and returns only `GymClass`, and returns `Optional` for a single lookup
- The service turns a missing class into `null`, and the controller turns that into a 404

The list endpoint goes beyond the homework.

## How it went

60 minutes of building. One sticking point: `Optional.of` threw a `NullPointerException` when the map had no match, fixed with `Optional.ofNullable`. The create, fetch, client-supplied `id`/`createdAt` and all-zero UUID tests passed.

After the first version, two follow-up commits moved the mapping and the object creation into the service, and split the code into `model`, `dto` and `mapper` packages.

## Worth revisiting

- The homework asked for `Optional` on lookup. It stops at the service here; step 4 carries it through to the controller.
- `DtoMapper` still has two commented-out methods.
- Open questions from the worksheet: why is `@JsonProperty` used, and what is a good package structure for data classes?

Scans: [lecture and homework](docs/lecture-and-homework.pdf), [daily worksheet](docs/daily-worksheet.pdf)
