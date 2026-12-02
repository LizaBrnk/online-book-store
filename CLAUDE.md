# CLAUDE.md

## Commands
```bash
./mvnw clean compile   # CI check; checkstyle runs here and fails the build
./mvnw test            # H2 in-memory
./mvnw spring-boot:run # needs DB_PASSWORD; optional DB_USERNAME (root), DB_URL
```

## Architecture
- Spring Boot 4.2, Java 17, MySQL at runtime, H2 (`MODE=MySQL`) in tests.
- Base package `com.example.onlinebookstore`: `model/` (entities), `repository/`, `service/` (interface + `impl/`),
  `controller/`, `dto/`, `mapper/`, `exception/`.
- Controllers return DTOs, never entities; business logic lives in services.
- `open-in-view=false`: load everything the response needs inside the service transaction.
- Schema is owned by Liquibase; `ddl-auto=validate` everywhere.

## Conventions
- Checkstyle: 4-space indent, max line 100, no wildcard imports, one ASCII-sorted import group (static first).
- Money is `BigDecimal`. No Lombok: explicit getters/setters + no-arg constructor.
- Every entity change needs a new changeset `db/changelog/changes/NN-description.yaml`, included from
  `db.changelog-master.yaml`. Never edit an applied changeset. Keep SQL H2-compatible.
- Never put DB credentials in `application.properties`.
- Don't pin versions Spring Boot manages (e.g. `hibernate-core`).
- Branch `feature/*`, PR to `main`. Don't commit `.idea/`, `.idea_backup/`, `target/`.
