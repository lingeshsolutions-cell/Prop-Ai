TeckStack
✅ Spring Tool Suite (STS)
✅ Java 21
✅ Maven
✅ PostgreSQL
✅ VS Code (for React later)
✅ Git
✅ Docker

Structure:
prop-ai
│
├── backend/
├── frontend/
├── docs/
├── database/
├── docker/
├── .gitignore
├── README.md
└── LICENSE

BAckend:
Client (React)
      │
      ▼
Controller
      │
      ▼
Service
      │
      ▼
Repository
      │
      ▼
PostgreSQL

AI Architecture:
Client
   │
Controller
   │
Service
   │
AI Service
   │
Repository
   │
Database




                        Internet
                            │
                            ▼
                     React (Next.js)
                            │
                            ▼
                     Spring Boot API
                            │
      ┌─────────────────────┼─────────────────────┐
      ▼                     ▼                     ▼
 Authentication       Property Service      Chat Service
      │                     │                     │
      ▼                     ▼                     ▼
 PostgreSQL          PostgreSQL + pgvector    Gemini/OpenAI
      │
      ▼
    Flyway