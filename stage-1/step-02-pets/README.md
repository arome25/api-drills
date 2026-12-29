# Step 2: Pets API

Services and how Spring connects objects. Built 27 December 2026.

## What it was meant to teach

The controller deals with HTTP, the service holds the rules, the repository holds the data.

- What dependency injection is, and who creates the service object
- Constructor injection instead of `new`
- What each layer does and must not do

| Part | Does | Must not |
|---|---|---|
| Controller | Reads the request, calls the service, picks status and headers | Create IDs or use the repository |
| Service | Creates the pet and its ID, asks the repository to save or find | Know about status codes or `ResponseEntity` |
| Repository | Keeps pets in memory | Make decisions |

Lecture: the [Spring reference on dependency injection](https://docs.spring.io/spring-framework/reference/core/beans/dependencies/factory-collaborators.html) (introduction and constructor-based part) and [Baeldung on constructor injection](https://www.baeldung.com/constructor-injection-in-spring).

The homework was to rebuild step 1 from an empty project with a new subject, adding a service and keeping pets in a map keyed by ID.

## What was built

| Method | Path | Success | Errors |
|---|---|---|---|
| GET | `/api/v1/pets` | 200, all pets | |
| GET | `/api/v1/pets/{id}` | 200 | 404 unknown ID, 400 if not a UUID |
| POST | `/api/v1/pets` | 201 with `Location` | |

```json
{"name": "Biscuit", "species": "dog"}
```

- `PetController` → `PetService` → `PetRepository`, connected by constructor injection
- The service creates the ID
- The repository uses a `HashMap`, lost on restart
- `CreatePetRequest` is the request DTO, `Pet` is the stored record and the response

The list endpoint goes beyond the homework.

## How it went

40 minutes of building, with help from the `HashMap` documentation and step 1's code for `ResponseEntity`. The four acceptance tests passed. The "branch and pull request" requirement was skipped.

## Worth revisiting

- The lecture answer says the controller creates the service. It is Spring's container that creates it, at startup, and passes it into the controller's constructor.
- The worksheet says the controller hands data to the repository. In this code it goes through the service.
- Open questions from the worksheet: what do `@Autowired` and `@Configuration` do, what is a POJO, is each injected object a singleton, and what are best practices for services?

Scans: [lecture and homework](docs/lecture-and-homework.pdf), [daily worksheet](docs/daily-worksheet.pdf)
