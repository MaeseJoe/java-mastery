# Java Mastery — Movie Catalog API

Backend for a movie catalog with reviews and personal watchlists, built to practise modern Java (8 → 21) and the Spring ecosystem.

## Tech stack

- Java 21
- Spring Boot 4.2 (Spring MVC, Spring Data JPA, Validation, Actuator)
- Flyway for database migrations
- H2 (in-memory) for local development; PostgreSQL planned
- JUnit 5, AssertJ, Mockito, Testcontainers

## Requirements

- JDK 21
- No local Maven installation needed: use the Maven Wrapper (`mvnw`).

## Running the application

```bash
./mvnw spring-boot:run        # Linux / macOS / Git Bash
mvnw.cmd spring-boot:run      # Windows (cmd / PowerShell)
```

| What | URL |
|---|---|
| Health check | http://localhost:8080/actuator/health |
| H2 console | http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:javamastery`, user `sa`, empty password) |

## Running the tests

```bash
./mvnw test
```

## Project structure

```
src/main/java/com/maesejoe/javamastery   application code
src/main/resources/application.yaml      configuration
src/main/resources/db/migration          Flyway migrations (V1__description.sql, ...)
src/test/java/com/maesejoe/javamastery   tests
```
