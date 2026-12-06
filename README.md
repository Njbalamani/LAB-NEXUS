# LabNexus (Lab-Nexus)

> **Repository:** [Njbalamani/LAB-NEXUS](https://github.com/Njbalamani/LAB-NEXUS)  
> **Folder name in repo:** `Lab-Nexus` (this local workspace folder may be named `LabNexus`; rename to `Lab-Nexus` before pushing if you want an exact match).

<p align="center">
  <b>Enterprise Laboratory Information Management System (LIMS)</b><br/>
  Sample lifecycle, experiments, results, equipment, quality, documents, and notifications in one platform.
</p>

<p align="center">
  <img alt="Stack" src="https://img.shields.io/badge/Backend-Java%2021%20%7C%20Spring%20Boot-0f766e" />
  <img alt="Frontend" src="https://img.shields.io/badge/Frontend-React%20%7C%20TypeScript%20%7C%20Vite-2563eb" />
  <img alt="DB" src="https://img.shields.io/badge/Data-PostgreSQL%20%7C%20Redis-334155" />
</p>

---

## Overview

**LabNexus** (repository folder often named **Lab-Nexus**) is an enterprise-grade LIMS designed for research, pharmaceutical, chemical, education, and testing labs. It supports secure operations, role-based access, and end-to-end traceability across lab workflows.

### Key capabilities (current scaffold + implemented modules)

- **Authentication & security**: JWT-based login, BCrypt password hashing, role-aware APIs (Spring Security)
- **Samples**: registration/listing, status tracking model, barcode/QR fields in model
- **Experiments & test results**: experiment records and linked test results (basic CRUD/list flows)
- **Equipment**: registry/list/create
- **Quality records**: nonconformance/quality entries (basic CRUD/list)
- **Documents (metadata)**: document records with storage path metadata (basic CRUD/list)
- **Notifications**: user-targeted notifications (basic create/list by user)
- **Dashboard**: real counts from API (`/api/dashboard/summary`)

> Some modules described in the full product vision (advanced workflows, full file upload pipeline, complete audit UI, etc.) are incremental and can be extended on this base.

---

## Architecture

### High-level architecture

```mermaid
flowchart LR
  U[User Browser] --> FE[React + Vite Frontend]
  FE -->|REST /api/*| BE[Spring Boot API]
  BE --> SEC[Spring Security + JWT]
  BE --> JPA[Spring Data JPA / Hibernate]
  JPA --> PG[(PostgreSQL)]
  BE --> RD[(Redis - optional/cache)]
  BE --> DOC[OpenAPI / Swagger]
```

### Backend layering (clean architecture)

```mermaid
flowchart TB
  C[Controller Layer] --> S[Service Layer]
  S --> R[Repository Layer]
  R --> E[Entity Layer]
  S --> D[DTO Layer]
  BEALL[Security | Exception Handling | Config] -. cross-cutting .-> C
  BEALL -.-> S
```

---

## Repository structure

```
LabNexus/ (or Lab-Nexus/)
├── backend/                 # Spring Boot (Java 21)
│   ├── src/main/java/...    # com.labnexus.*
│   └── src/main/resources/  # application.yml
├── frontend/                # React + TypeScript + Vite + Tailwind
│   └── src/
├── docs/                    # Documentation assets (extend as needed)
├── .env.example
├── LICENSE
└── README.md
```

---

## Requirements

### Prerequisites

| Component | Recommended |
|----------|-------------|
| Java (JDK) | **21** |
| Maven | 3.9+ |
| Node.js | 18+ (LTS recommended) |
| npm | 9+ (bundled with Node) |
| PostgreSQL | 14+ |
| Redis | 6+ (optional for current features; recommended for future caching) |

### Default local endpoints

| Service | URL |
|---------|-----|
| Frontend (Vite) | http://localhost:5173 |
| Backend API | http://localhost:8080 |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| OpenAPI JSON | http://localhost:8080/api/docs |

---

## Environment configuration

1. Copy the example file and adjust values:

```bash
cp .env.example .env
```

2. Key variables (see [`.env.example`](.env.example)):

- `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`
- `REDIS_HOST`, `REDIS_PORT` (optional now)
- `JWT_SECRET`, `JWT_EXPIRATION_MS`, `JWT_REFRESH_EXPIRATION_MS`
- `MAIL_*` (optional)
- `CORS_ALLOWED_ORIGINS` (e.g. `http://localhost:5173`)

> **Security:** Never commit real secrets. Rotate `JWT_SECRET` in production.

---

## Installation & run (local development)

### 1) Database (PostgreSQL)

Create a database and user (example):

```sql
CREATE DATABASE labnexus;
CREATE USER labnexus WITH PASSWORD 'labnexus';
GRANT ALL PRIVILEGES ON DATABASE labnexus TO labnexus;
```

Ensure PostgreSQL is running and matches `DB_URL` in your environment.

### 2) Backend (Spring Boot)

From the repository root:

```bash
cd backend
mvn spring-boot:run
```

Or build a jar:

```bash
cd backend
mvn clean package -DskipTests
java -jar target/labnexus-backend-0.0.1-SNAPSHOT.jar
```

**Seeded admin (on first run, if not present):**

- Email: `admin@labnexus.local`
- Password: `Admin@123`

### 3) Frontend (Vite)

```bash
cd frontend
npm install
npm run dev
```

Open http://localhost:5173.

The frontend is configured to proxy `/api` to `http://localhost:8080` in development (see `vite.config.ts`).

---

## Useful commands

### Backend

| Task | Command |
|------|---------|
| Run app | `cd backend && mvn spring-boot:run` |
| Build (skip tests) | `cd backend && mvn clean package -DskipTests` |
| Run tests (when added) | `cd backend && mvn test` |

### Frontend

| Task | Command |
|------|---------|
| Install | `cd frontend && npm install` |
| Dev server | `cd frontend && npm run dev` |
| Build | `cd frontend && npm run build` |
| Preview build | `cd frontend && npm run preview` |

---

## API notes

- Authenticate via `POST /api/auth/login` with JSON body:

```json
{
  "email": "admin@labnexus.local",
  "password": "Admin@123"
}
```

- Use the returned JWT as: `Authorization: Bearer <token>` for protected endpoints.
- Explore and test endpoints via Swagger UI at `/swagger-ui.html`.

---

## Sample flow (high level)

```mermaid
sequenceDiagram
  participant Client
  participant API as LabNexus API
  participant DB as PostgreSQL

  Client->>API: POST /api/auth/login
  API->>DB: Validate user
  DB-->>API: User record
  API-->>Client: JWT token

  Client->>API: GET /api/samples (Bearer token)
  API->>DB: Query samples
  DB-->>API: Results
  API-->>Client: Sample list
```

---

## Deployment notes (GitHub)

- If your GitHub repository is **`Njbalamani/LAB-NEXUS`** and the root folder is named **`Lab-Nexus`**, keep that folder name in the repo to match links and team conventions.
- Recommended: use environment variables / secret manager for production (do not rely on `.env` files in CI).
- This project does **not** require Docker for local development; Docker can be added later if desired.

---

## Roadmap (suggested)

- Complete sample movement chains and custody UI
- Full experiment workflow states + approvals
- Result validation rules engine + out-of-range automation
- Equipment calibration/maintenance scheduling + alerts
- Inventory (chemicals/reagents), QA workflows, document storage integration
- Audit log viewer and export/reporting (PDF/CSV)

---

## Contributing

1. Create a feature branch
2. Follow existing code style and layering
3. Add tests for new backend logic where applicable
4. Open a pull request with a clear description

---

## License

This project is licensed under the **MIT License**. See [LICENSE](LICENSE).

**Author:** N J Bala Manikantan