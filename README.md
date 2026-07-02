# Media Mentions Tracker

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![MongoDB](https://img.shields.io/badge/MongoDB-7-green)
![Kafka](https://img.shields.io/badge/Apache%20Kafka-3.7-black)
![Docker](https://img.shields.io/badge/Docker-Compose-blue)
![CI](https://img.shields.io/badge/CI-GitHub%20Actions-blue)

**Topics:** `java` · `spring-boot` · `rest-api` · `microservices` · `kafka` · `mysql` · `mongodb` · `docker` · `distributed-systems`

A portfolio backend that ingests brand **mentions** from media sources, processes them
asynchronously to assign sentiment, and exposes a REST API to query them. Built to
exercise the exact stack in the **Meltwater Software Engineer (Level 2)** posting.

> This mirrors Meltwater's real product shape: a social-listening pipeline that ingests
> and processes large volumes of data to power insights.

## Skills demonstrated

| Requirement | Where it shows up |
|---|---|
| **Java 17 + OOP** | Layered design (controller → service → repository), DTOs, small single-responsibility components |
| **Spring Boot** | REST controllers, dependency injection, validation, global exception handling, Actuator |
| **MySQL (SQL)** | `Source` reference data via Spring Data JPA |
| **MongoDB (NoSQL)** | High-volume `Mention` documents via Spring Data MongoDB |
| **Microservices / messaging** | Kafka producer on ingest + `@KafkaListener` worker for async processing |
| **Distributed-systems thinking** | Ingest is decoupled from processing; the endpoint stays fast under load |
| **Testing** | JUnit 5 unit test + `@WebMvcTest` slice test with Mockito |
| **Cloud / delivery** | Dockerfile, Docker Compose, GitHub Actions CI |

## Architecture

```
POST /api/mentions ──► MentionService.ingest()
                          │  save raw doc          ┌────────────┐
                          ├──────────────────────► │  MongoDB   │
                          │  publish id            └────────────┘
                          ▼
                     ┌─────────┐   consume id   ┌──────────────────┐
                     │  Kafka  │ ─────────────► │ MentionProcessor │
                     └─────────┘                │  + sentiment     │
                                                │  update doc      │
                                                └──────────────────┘

/api/sources ──► SourceService ──► MySQL (relational reference data)
```

**Why two databases?** `Source` data is low-volume, relational, and queried by joins →
MySQL. `Mention` data is high-volume, write-heavy, and schema-flexible → MongoDB. Being
able to justify that split is a likely interview question.

## Prerequisites

- Java 17 (installed)
- Maven — install with `brew install maven`
- Docker (for MySQL, MongoDB, Kafka)

## Run it

```bash
# 1. Start infrastructure
docker compose up -d

# 2. Run the app
mvn spring-boot:run

# 3. Register a source (MySQL)
curl -X POST localhost:8080/api/sources \
  -H 'Content-Type: application/json' \
  -d '{"name":"TechCrunch","type":"NEWS","url":"https://techcrunch.com"}'

# 4. Ingest a mention (MongoDB + Kafka async processing)
curl -X POST localhost:8080/api/mentions \
  -H 'Content-Type: application/json' \
  -d '{"brand":"Meltwater","sourceName":"TechCrunch","content":"Meltwater had a great launch, amazing product"}'

# 5. Query by brand (paginated) — sentiment is populated by the async worker
curl "localhost:8080/api/mentions?brand=Meltwater&page=0&size=20"
curl "localhost:8080/api/mentions/count?brand=Meltwater"
```

## Test

```bash
mvn test
```

The test suite (`SentimentAnalyzerTest`, `MentionControllerTest`) runs with **no
infrastructure** — it uses a mocked service and a pure unit test, so CI stays fast and
green without spinning up MySQL/Mongo/Kafka.

## API

| Method | Path | Description |
|---|---|---|
| `POST` | `/api/sources` | Register a media source |
| `GET`  | `/api/sources` | List sources |
| `GET`  | `/api/sources/{id}` | Get one source |
| `POST` | `/api/mentions` | Ingest a mention (triggers async processing) |
| `GET`  | `/api/mentions/{id}` | Get one mention |
| `GET`  | `/api/mentions?brand=&page=&size=` | Paginated query by brand |
| `GET`  | `/api/mentions/count?brand=` | Count mentions for a brand |
| `GET`  | `/actuator/health` | Health check |

## Ideas to extend (talking points for interviews)

- Add **Spring Security + JWT** to protect the ingest endpoint.
- Add a **dead-letter topic** and retry policy for failed processing.
- Replace the toy `SentimentAnalyzer` with a real NLP/ML call.
- Add **Testcontainers** integration tests against real MySQL/Mongo/Kafka.
- Deploy to **AWS** (ECS + RDS + MSK / DocumentDB) and wire it into the CI pipeline.

---
*Built as the flagship project from a study roadmap targeting the Meltwater SWE L2 role.*
