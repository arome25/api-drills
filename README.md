# api-drills

A learning repository for practising REST API development with Java and Spring Boot.

Each drill is a small, self-contained Maven project. Drills are numbered as steps and grouped into stages.

## Drills

| Step | Project | Topic | Base path | Operations | Notes |
|---|---|---|---|---|---|
| 1 | [Books](stage-1/step-01-books) | Requests, responses and controllers | `/api/v1/books` | List, get by ID, create | [Homework](stage-1/step-01-books/docs/lecture-and-homework.pdf), [worksheet](stage-1/step-01-books/docs/daily-worksheet.pdf) |
| 2 | [Pets](stage-1/step-02-pets) | Services and dependency injection | `/api/v1/pets` | List, get by ID, create | [Homework](stage-1/step-02-pets/docs/lecture-and-homework.pdf), [worksheet](stage-1/step-02-pets/docs/daily-worksheet.pdf) |
| 3 | [Gym classes](stage-1/step-03-gym-classes) | Request and response objects (DTOs) | `/api/v1/classes` | List, get by ID, create | [Homework](stage-1/step-03-gym-classes/docs/lecture-and-homework.pdf), [worksheet](stage-1/step-03-gym-classes/docs/daily-worksheet.pdf) |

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
    └── docs/        completed lecture, homework and worksheet scans
templates/           blank sheets and the learning plan
```

Git settings for all drills are in the root `.gitignore` and `.gitattributes`.

## Templates

- [Start Here](templates/Start%20Here.pdf): what to print and the daily routine
- [API Learning Plan](templates/API%20Learning%20Plan.pdf)
- [Daily API Worksheet](templates/Daily%20API%20Worksheet.pdf)
- [Design Question Worksheet](templates/Design%20Question%20Worksheet.pdf)
- [Weekly Review](templates/Weekly%20Review.pdf)
- [Coding Problem Log](templates/Coding%20Problem%20Log.pdf)
- Lecture and homework: [Step 1](templates/Step%201%20Lecture%20and%20Homework.pdf), [Step 2](templates/Step%202%20Lecture%20and%20Homework.pdf), [Step 3](templates/Step%203%20Lecture%20and%20Homework.pdf)

Each step was originally its own repository. Their commit histories were merged into this one.
