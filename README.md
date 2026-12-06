# LabNexus (Lab-Nexus)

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

## Repository layout

This repository contains the full LabNexus (Lab-Nexus) project under the **`Lab-Nexus/`** folder.

- **Project source (use this):** [`Lab-Nexus/`](./Lab-Nexus)

```text
LAB-NEXUS/
└── Lab-Nexus/
    ├── backend/
    ├── frontend/
    ├── docs/
    ├── .env.example
    ├── LICENSE
    └── README.md
```

For complete documentation (architecture diagrams, setup, commands, API notes), open:

👉 **[Lab-Nexus/README.md](./Lab-Nexus/README.md)**

---

## Quick start (from repo root)

```bash
cd Lab-Nexus/backend
# configure env (see Lab-Nexus/.env.example), then:
mvn spring-boot:run
```

```bash
cd Lab-Nexus/frontend
npm install
npm run dev
```

Frontend: http://localhost:5173 · Backend: http://localhost:8080 · Swagger: http://localhost:8080/swagger-ui.html

---

## License

MIT License. See [LICENSE](LICENSE). **Author:** N J Bala Manikantan