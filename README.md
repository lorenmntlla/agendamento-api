# Agendamento API

REST API for scheduling appointments.

> **Status:** work in progress. The domain model is in place; the persistence, service, and HTTP layers are next.

## Tech stack

- Java 21
- Spring Boot 4.2.0 (Web MVC, Data JPA, Bean Validation)
- H2 for local development, PostgreSQL for production
- springdoc-openapi (Swagger UI)
- Maven Wrapper

## Requirements

- JDK 21 or newer
- No local Maven installation needed — use `./mvnw`

## Running locally

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

|     Tool     |                  URL                  |
|--------------|---------------------------------------|
| Swagger UI   | http://localhost:8080/swagger-ui.html |
| OpenAPI JSON | http://localhost:8080/v3/api-docs     |
| H2 console   | http://localhost:8080/h2-console      |

## Running tests

```bash
./mvnw test
```

## Domain model

|     Entity     |                                Fields                                   |                       Notes                       |
|----------------|-------------------------------------------------------------------------|---------------------------------------------------|
| `Paciente`     | `id`, `nome`, `cpf`                                                     | CPF is unique                                     |
| `Profissional` | `id`, `nome`, `cpf`                                                     | CPF is unique                                     |
| `Unidade`      | `id`, `nome`, `cep`, `numero`                                           | Health unit                                       |
| `Agendamento`  | `id`, `paciente`, `profissional`, `unidade`, `inicio`, `fim`, `status`  | Links a patient to a professional, unit, and time |

`StatusAgendamento`: `AGENDADO` → `CONFIRMADO` → `REALIZADO`, or `CANCELADO`.

## Project structure

```
src/main/java/dev/lorenmntlla/agendamento_api/
├── AgendamentoApiApplication.java
└── domain/
    ├── Agendamento.java
    ├── Paciente.java
    ├── Profissional.java
    ├── StatusAgendamento.java
    └── Unidade.java
```

Planned layers:

```
api/        controllers, DTOs, exception handlers
service/    business rules and transactions
repository/ Spring Data JPA interfaces
domain/     entities and domain rules
```

## Configuration

Settings live in `src/main/resources/application.yml`.

- `spring.jpa.hibernate.ddl-auto: update` is used for development only.
- Before production, replace it with database migrations (Flyway or Liquibase) and set `ddl-auto: validate`.
- `spring.jpa.open-in-view: false` keeps lazy loading inside transactions; map entities to DTOs in the service layer.

## Roadmap

- [x] Domain entities and relationships
- [x] Repositories (`Paciente`, `Profissional`, `Unidade`, `Agendamento`)
- [ ] Request/response DTOs with Bean Validation
- [ ] Services with business rules and transactions
- [ ] REST controllers
- [ ] Global error handling (`ProblemDetail`)
- [ ] Automated tests (unit, slice, integration)
- [ ] Database migrations
- [ ] PostgreSQL profile
- [ ] Authentication and authorization

## Planned endpoints

> Not implemented yet — listed here as the target API.

| Method | Path | Description |
|---|---|---|
| `POST` | `/api/pacientes` | Create a patient |
| `GET` | `/api/pacientes` | List patients (paginated) |
| `GET` | `/api/pacientes/{id}` | Get a patient |
| `PUT` | `/api/pacientes/{id}` | Update a patient |
| `DELETE` | `/api/pacientes/{id}` | Delete a patient |
| `POST` | `/api/agendamentos` | Schedule an appointment |
| `GET` | `/api/agendamentos` | List appointments (paginated) |
| `PATCH` | `/api/agendamentos/{id}/confirmar` | Confirm an appointment |
| `PATCH` | `/api/agendamentos/{id}/cancelar` | Cancel an appointment |

## Business rules (target)

- Appointments must be scheduled in the future.
- A professional cannot have two active appointments at the same time.
- Only `AGENDADO` appointments can be confirmed.
- `REALIZADO` appointments cannot be cancelled.
- CPF must be unique and valid.
