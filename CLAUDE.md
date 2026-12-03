# CLAUDE.md

## Commands
```bash
./mvnw clean compile   # CI check; checkstyle runs here and fails the build
./mvnw test            # H2 in-memory
./mvnw spring-boot:run # needs DB_PASSWORD (see Secrets); optional DB_USERNAME (root), DB_URL
```

## Stack
- Spring Boot 4.2, Java 17, MySQL at runtime, H2 (`MODE=MySQL`) in tests.
- Schema is owned by Liquibase; `ddl-auto=validate` everywhere, tests included.

## Architecture
Base package `com.example.onlinebookstore`:

| Package | Contents |
|---|---|
| `model/` | entities |
| `repository/` | Spring Data repositories |
| `service/` | interfaces; implementations in `service/impl/` |
| `controller/`, `dto/`, `mapper/` | web layer: controllers return DTOs, never entities |
| `config/` | configuration and startup runners (e.g. `BookDataInitializer`) |
| `exception/` | custom exceptions and handlers |

- Business logic lives in services.
- `open-in-view=false`: load everything the response needs inside the service transaction.

## Code style
- Checkstyle: 4-space indent, max line 100, no wildcard imports, one ASCII-sorted import group
  (static first).
- No Lombok: explicit getters/setters + no-arg constructor.
- Money is `BigDecimal`.

## Database
- Every entity change needs a new changeset `db/changelog/changes/NN-description.yaml`, included
  from `db.changelog-master.yaml`.
- Never edit an applied changeset.
- Keep SQL H2-compatible.

## Secrets
- Never put DB credentials in `application.properties`, not even as a `${VAR:default}` fallback.
- Local values go in `.env` (git-ignored, loaded via `spring.config.import`). Copy `.env.example`
  to start.

## Dependencies
- Don't pin versions Spring Boot manages (e.g. `hibernate-core`).

## Git
- Branch `feature/*`, PR to `main`.
- Don't commit `.env`, `.idea/`, `.idea_backup/`, `target/`.
