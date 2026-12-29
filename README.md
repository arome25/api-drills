# api-drills

A learning repository for practising REST API development with Java and Spring Boot.

Each drill is a small, self-contained Maven project. Drills are numbered as steps and grouped into stages.

## Drills

Each step has its own README covering what it was meant to teach, what was built and what to revisit.

| Step | Project | Topic | New in this step | Base path |
|---|---|---|---|---|
| 1 | [Books](stage-1/step-01-books/README.md) | Requests, responses and controllers | Controller, repository, `201` and `404` | `/api/v1/books` |
| 2 | [Pets](stage-1/step-02-pets/README.md) | Services and dependency injection | Service layer, constructor injection | `/api/v1/pets` |
| 3 | [Gym classes](stage-1/step-03-gym-classes/README.md) | Request and response objects (DTOs) | Separate request, response and model types | `/api/v1/classes` |
| 4 | [Movies](stage-1/step-04-validation/README.md) | Validation | Bean Validation, `400` on bad input | `/api/v1/movies` |

Every API can list, get by ID and create. Data is held in memory and is lost on restart.

## Learning plan

The goals, in order, are backend development (starting with API creation and design), being ready for a backend job, and system design. The full plan is in [API Learning Plan](templates/API%20Learning%20Plan.pdf).

| Stage | Focus | Steps |
|---|---|---|
| 1 | How an API works | 1–11 |
| 2 | API design and databases | 12–17 |
| 3 | Making it trustworthy | 18–22 |
| 4 | Cloud (AWS) | 23–27 |
| 5 | Proof: a deployed full stack project | 28–30 |
| 6 | System design | 31–34 |
| 7 | Applying (optional) | 35–37 |

Each step follows the same loop: lecture, short design sketch, build by hand, review, explain it back.

## Running a drill

Requires JDK 21 or later. Each API starts on port 8080, so run one at a time.

```bash
cd stage-1/step-01-books
./mvnw spring-boot:run   # start the API
./mvnw test              # run the tests
```

## Layout

```
stage-N/
└── step-NN-name/    one Maven project per drill, with its README
    └── docs/        completed lecture, homework and worksheet scans
templates/           blank sheets and the learning plan
```

Git settings for all drills are in the root `.gitignore` and `.gitattributes`.

## Templates

The [templates README](templates/README.md) has clickable lecture links.

- [Start Here](templates/Start%20Here.pdf): what to print and the daily routine
- [API Learning Plan](templates/API%20Learning%20Plan.pdf)
- [Daily API Worksheet](templates/Daily%20API%20Worksheet.pdf)
- [Design Question Worksheet](templates/Design%20Question%20Worksheet.pdf)
- [Weekly Review](templates/Weekly%20Review.pdf)
- [Coding Problem Log](templates/Coding%20Problem%20Log.pdf)
- Lecture and homework: [Step 1](templates/Step%201%20Lecture%20and%20Homework.pdf), [Step 2](templates/Step%202%20Lecture%20and%20Homework.pdf), [Step 3](templates/Step%203%20Lecture%20and%20Homework.pdf), [Step 4](templates/Step%204%20Lecture%20and%20Homework.pdf)

Steps 1–3 were originally separate repositories. Their commit histories were merged into this one.
