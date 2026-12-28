# api-drills

A learning repository for practising REST API development with Java and Spring Boot.

Each drill is a small, self-contained Maven project. Drills are numbered as steps and grouped into stages.

## Drills

| Stage | Step | Project | Base path | Operations |
|---|---|---|---|---|
| 1 | 1 | [Books](stage-1/step-01-books) | `/api/v1/books` | List, get by ID, create |
| 1 | 2 | [Pets](stage-1/step-02-pets) | `/api/v1/pets` | List, get by ID, create |
| 1 | 3 | [Gym classes](stage-1/step-03-gym-classes) | `/api/v1/classes` | List, get by ID, create |

## Running a drill

Requires JDK 21 or later.

```bash
cd stage-1/step-01-books
./mvnw spring-boot:run   # start the API
./mvnw test              # run the tests
```

## Layout

```
stage-N/
└── step-NN-name/    one Maven project per drill
```

Git settings for all drills are in the root `.gitignore` and `.gitattributes`.

Each step was originally its own repository. Their commit histories were merged into this one.
