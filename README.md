# DevConnect (Group A)

Spring Boot + Spring Data JPA + PostgreSQL backend for managing **Developers** and **Projects** under `/api/v1/developers` and `/api/v1/projects`.

**Group:** Group A  
**Repository:** `https://github.com/jayadathub/DevConnect.git`

---

## Setup & Database Instructions

1. **Prerequisites:** Java 17+, PostgreSQL running on `localhost:5432`.
2. **Create database & user** (matching `src/main/resources/application.properties`):
   ```sql
   CREATE USER devconnect_a WITH PASSWORD 'scaler123';
   CREATE DATABASE devconnecta OWNER devconnect_a;
   GRANT ALL PRIVILEGES ON DATABASE devconnecta TO devconnect_a;
   ```
   On PostgreSQL 15+, also grant schema privileges inside `devconnecta`:
   ```sql
   \c devconnecta
   GRANT ALL ON SCHEMA public TO devconnect_a;
   ```
   *(Alternatively, update `spring.datasource.url`, `spring.datasource.username`, and `spring.datasource.password` in `src/main/resources/application.properties` to match your local PostgreSQL credentials.)*
3. **Run the application:**
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```
   The server starts on `http://localhost:8080`, and Hibernate (`spring.jpa.hibernate.ddl-auto=update`) creates/updates the tables automatically.

---

## API Endpoints

### Health
| Method | Path | Description |
|---|---|---|
| `GET` | `/health` | Basic liveness message |
| `GET` | `/api/v1/status` | Application status JSON |

### Developers (`/api/v1/developers`)
| Method | Path | Request Body | Responses |
|---|---|---|---|
| `POST` | `/api/v1/developers` | `CreateDeveloperRequestDTO` | `201 Created` (`DeveloperResponseDTO`), `409 Conflict` (duplicate email/phone) |
| `GET` | `/api/v1/developers` | — | `200 OK` (`List<DeveloperResponseDTO>`), `404 Not Found` (empty) |
| `GET` | `/api/v1/developers/{id}` | — | `200 OK` (`DeveloperResponseDTO`), `404 Not Found` |
| `GET` | `/api/v1/developers/search?skill=...` | — | `200 OK` (`List<DeveloperResponseDTO>`), `404 Not Found` |
| `PUT` | `/api/v1/developers/{id}` | `UpdateDeveloperRequestDTO` | `200 OK` (`DeveloperResponseDTO`), `404 Not Found`, `409 Conflict` |
| `PATCH` | `/api/v1/developers/{id}` | `PatchDeveloperRequestDTO` | `200 OK` (`DeveloperResponseDTO`), `404 Not Found`, `409 Conflict` |

### Projects (`/api/v1/projects`)
| Method | Path | Request Body | Responses |
|---|---|---|---|
| `POST` | `/api/v1/projects` | `CreateProjectRequestDTO` | `201 Created` (`ProjectResponseDTO`), `404 Not Found` (unknown `ownerId`), `409 Conflict` (duplicate `name` + `ownerId`) |
| `GET` | `/api/v1/projects` | — | `200 OK` (`List<ProjectResponseDTO>`), `404 Not Found` (empty) |
| `GET` | `/api/v1/projects/{id}` | — | `200 OK` (`ProjectResponseDTO`), `404 Not Found` |
| `GET` | `/api/v1/projects/search?skill=...` | — | `200 OK` (`List<ProjectResponseDTO>`), `404 Not Found` |
| `GET` | `/api/v1/projects/developers/{id}` | — | `200 OK` (`List<ProjectResponseDTO>`), `404 Not Found` |
| `PUT` | `/api/v1/projects/{id}` | `UpdateProjectRequestDTO` | `200 OK` (`ProjectResponseDTO`), `404 Not Found`, `409 Conflict` |
| `PATCH` | `/api/v1/projects/{id}` | `PatchProjectRequestDTO` | `200 OK` (`ProjectResponseDTO`), `404 Not Found`, `409 Conflict` |

---

## Request & Response DTO Fields

### Developer DTOs
- **`CreateDeveloperRequestDTO` / `UpdateDeveloperRequestDTO`:**
  - `name` (`String`), `email` (`String`), `phoneNumber` (`String`), `bio` (`String`), `skills` (`List<String>`), `linkedInUrl` (`String`), `githubUrl` (`String`)
  - Server-controlled fields (`developerId`, `createdAt`, `updatedAt`) are excluded.
  - `PUT` (`UpdateDeveloperRequestDTO`) replaces all client-editable fields (omitted/`null` optional fields overwrite existing values).
- **`PatchDeveloperRequestDTO`:**
  - Same client-editable fields, all optional. Omitted fields remain unchanged; explicit JSON `null` values also deserialize to `null` and are ignored (left unchanged) rather than clearing fields.
- **`DeveloperResponseDTO`:**
  - `id` (`Long`), `name`, `email`, `phoneNumber`, `bio`, `skills` (`List<String>`), `linkedInUrl`, `githubUrl`, `createdAt` (`LocalDateTime`), `updatedAt` (`LocalDateTime`).

### Project DTOs
- **`CreateProjectRequestDTO` / `UpdateProjectRequestDTO`:**
  - `name` (`String`), `description` (`String`), `status` (`String`), `ownerId` (`Long` — references `Developer` by ID instead of a nested entity)
  - Server-controlled fields (`id`, `createdAt`, `updatedAt`) and `members` are excluded.
  - `PUT` (`UpdateProjectRequestDTO`) replaces all client-editable fields.
- **`PatchProjectRequestDTO`:**
  - Same fields, all optional. Omitted fields remain unchanged; explicit JSON `null` values are ignored (no-op).
- **`ProjectResponseDTO`:**
  - `id` (`Long`), `name`, `description`, `status`, `ownerId` (`Long`), `memberDeveloperIds` (`List<Long>` — bounded ID list instead of nested `ProjectMember` entity graph), `createdAt` (`LocalDateTime`), `updatedAt` (`LocalDateTime`).

---

## Postman Collection & Checks Performed

- **Postman Collection:** Import [`DevConnect.postman_collection.json`](./DevConnect.postman_collection.json) (covers Health, Developer CRUD/search/conflicts, and Project CRUD/search/developer-lookup/conflicts).
- **Checks Performed:**
  - `.\mvnw.cmd clean test-compile` — **Passed** (`BUILD SUCCESS`, 26 main + 1 test source files compiled cleanly).
  - Live API & PostgreSQL verification (`.\mvnw.cmd spring-boot:run` on `localhost:8080` + PostgreSQL `devconnecta`):
    - **Health:** `GET /health` -> `200 OK`.
    - **Developers:** `POST` (`201 Created`), duplicate `POST` (`409 Conflict`), `GET` all (`200 OK`), `GET /{id}` (`200 OK` / `404 Not Found`), `GET /search?skill=...` (`200 OK` matching / `404 Not Found` non-matching), `PUT /{id}` (`200 OK` full replace), `PATCH /{id}` (`200 OK` partial update preserving untouched/null fields).
    - **Projects:** `POST` (`201 Created`), unknown `ownerId` (`404 Not Found`), duplicate `(name, ownerId)` (`409 Conflict`), `GET` all (`200 OK`), `GET /{id}` (`200 OK` / `404 Not Found`), `GET /developers/{id}` (`200 OK` / `404 Not Found`), `GET /search?skill=...` (`404 Not Found` when no matching `project_tech_stack` rows exist), `PUT /{id}` (`200 OK` full replace), `PATCH /{id}` (`200 OK` partial update preserving untouched/null fields).
    - **Restart persistence:** Stopped and restarted the Spring Boot app, then re-fetched `GET /api/v1/developers/1` and `GET /api/v1/projects/1` (`200 OK`, all `PUT`/`PATCH` updates persisted in PostgreSQL with DTO-only JSON responses).
  - Unauthenticated remote check (`git -c credential.helper= ls-remote https://github.com/jayadathub/DevConnect.git`) — **Passed** (publicly accessible).

---

## Incomplete / Out-of-Scope Work
- No dedicated endpoints exist yet to create or manage `Skill`, `ProjectTechStack`, or `ProjectMember` records directly via HTTP (so `GET /api/v1/projects/search?skill=...` and `memberDeveloperIds` in `ProjectResponseDTO` rely on rows present in `skills`, `project_tech_stack`, and `project_members`).
- Unused sample method `DeveloperRepository.findByEmailAndPhoneNumber` (from the upstream starter) is kept untouched and not invoked by services.
- Bean Validation (`@Valid`), global `@RestControllerAdvice` exception handling, authentication, and pagination are not included in this submission.
