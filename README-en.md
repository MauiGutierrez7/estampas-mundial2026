# World Cup 2026 Sticker Album

This is a small Spring Boot project to manage a World Cup 2026 sticker album: track collected stickers, manage duplicates, view progress, and interact via a simple REST API.

## Overview

The application models an official sticker album and provides:

- Initialization of the album structure (special sections + teams).
- Toggling a sticker as collected.
- Tracking duplicate stickers (increment/decrement duplicates).
- A REST API to list and update stickers and a static frontend to visualize the album.

Data is persisted in an H2 database stored on disk. On first run the application populates the DB with the album structure if the database is empty.

## Key features

- Automatic data initialization (`DataInitializer`).
- REST endpoints to list stickers, toggle collected state and manage duplicates (`EstampaController`).
- Simple Spring Data JPA repository (`EstampaRepository`).
- Static single-page frontend at `src/main/resources/static/index.html`.
- H2 database with web console enabled.

## Implementation (high-level)

- Language: Java 17+ (Spring Boot)
- Persistence: Spring Data JPA + H2
- Frontend: Static HTML/CSS/JS served from `src/main/resources/static`

## Data model

Main entity: `Estampa` (Sticker).

- Relevant fields:
  - `id` (Long): Primary key.
  - `equipo` (String): Team or special section name (e.g. `FWC`, `Coca Cola`, `Mexico`).
  - `numero` (Integer): Sticker number inside the section.
  - `obtenida` (Boolean): Whether the sticker is collected.
  - `repetidas` (Integer): Number of duplicate copies available.

See the implementation at: [src/main/java/com/album/mundial/Estampa.java](src/main/java/com/album/mundial/Estampa.java)

## REST API

Base: `GET /api/estampas`

- `GET /api/estampas` — returns all stickers as JSON.
- `PUT /api/estampas/{id}` — toggles the `obtenida` (collected) flag for the sticker with id `{id}`.
- `PUT /api/estampas/{id}/repetida/{operacion}` — updates the duplicates counter; `{operacion}` may be `sumar` (add) or `restar` (subtract).

Examples:

Fetch all stickers (first 5):

```bash
curl -s http://localhost:8080/api/estampas | jq '.[0:5]'
```

Toggle sticker 12:

```bash
curl -X PUT http://localhost:8080/api/estampas/12
```

Add a duplicate to sticker 12 (also marks it as collected):

```bash
curl -X PUT http://localhost:8080/api/estampas/12/repetida/sumar
```

Remove a duplicate from sticker 12:

```bash
curl -X PUT http://localhost:8080/api/estampas/12/repetida/restar
```

Controller source: [src/main/java/com/album/mundial/EstampaController.java](src/main/java/com/album/mundial/EstampaController.java)

## Data initialization

On startup, if the database is empty, `DataInitializer` creates:

- `FWC` (19 stickers)
- Regular teams (each with 20 stickers)
- `Coca Cola` (14 stickers)

Full list is in: [src/main/java/com/album/mundial/DataInitializer.java](src/main/java/com/album/mundial/DataInitializer.java)

## Frontend

The minimal static frontend lives at: [src/main/resources/static/index.html](src/main/resources/static/index.html).

Features:

- Dashboard with overall progress (collected, missing, duplicates).
- Browse teams and special sections.
- Modal view for a team's stickers with controls to toggle collected and manage duplicates.

The frontend consumes the REST API described above.

## Configuration & running

Requirements:

- Java 17+ installed.
- Maven 3.6+ (or use the included wrapper `mvnw`).

Run in development:

```bash
./mvnw spring-boot:run
```

Or build and run the jar:

```bash
./mvnw package -DskipTests
java -jar target/EstampasMundial-0.0.1-SNAPSHOT.jar
```

Open the frontend at `http://localhost:8080/`.

API base: `http://localhost:8080/api/estampas`

H2 console: `http://localhost:8080/h2-console` (use `jdbc:h2:file:./mundial-db`, user `sa`, password `password` by default).

Config file: [src/main/resources/application.properties](src/main/resources/application.properties)

## Tests

There are basic tests to verify application startup: [test/java/com/album/mundial/DemoApplicationTests.java](test/java/com/album/mundial/DemoApplicationTests.java)

Run tests with:

```bash
./mvnw test
```

## Project structure (quick)

- [src/main/java/com/album/mundial/Estampa.java](src/main/java/com/album/mundial/Estampa.java) — JPA entity.
- [src/main/java/com/album/mundial/EstampaController.java](src/main/java/com/album/mundial/EstampaController.java) — REST controller.
- [src/main/java/com/album/mundial/EstampaRepository.java](src/main/java/com/album/mundial/EstampaRepository.java) — JPA repository.
- [src/main/java/com/album/mundial/DataInitializer.java](src/main/java/com/album/mundial/DataInitializer.java) — Initial data loader.
- [src/main/resources/static/index.html](src/main/resources/static/index.html) — Static frontend.

## Suggestions & next steps

- Add authentication and per-user inventories for multi-user support.
- Add filtered endpoints (by team, missing/collected).
- Add CSV import/export for backup and sharing.
- Move persistence to a production database (Postgres) if needed.

## Contributing

1. Fork the repository.
2. Create a branch: `feature/my-change`.
3. Commit and open a pull request.

## License

This is a personal/demo project. Add a license of your choice.

---

If you want me to commit this file to git (create branch, add, commit, push), tell me which branch name to use.
