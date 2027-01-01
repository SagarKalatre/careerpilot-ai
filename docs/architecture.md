
# CareerPilot AI – System Architecture

## 1. Architecture Overview

CareerPilot AI follows a layered full-stack architecture.

The React frontend communicates with the Spring Boot backend through REST APIs.

The backend manages authentication, business logic, database operations, AI integration and private file access.

## 2. High-Level Architecture

```text
             CANDIDATE
             RECRUITER
             ADMIN
                 |
                 v
          REACT FRONTEND
          React + Bootstrap
                 |
              HTTPS
                 |
                 v
         SPRING BOOT BACKEND
          REST API + JWT
                 |
       +---------+----------+
       |         |          |
       v         v          v
     MySQL   PostgreSQL   Gemini AI
             + pgvector   Spring AI
       |
       v
   CLOUDFLARE R2
   Private Storage
```

## 3. Technology Responsibilities

### Frontend
- React.js
- JavaScript
- Bootstrap
- React Router
- Axios

### Backend
- Java
- Spring Boot
- Spring Security
- JWT
- Spring AI
- Maven

### Database
- MySQL: Main application data.
- PostgreSQL: AI embedding storage.
- pgvector: Vector similarity search.

### AI
- Google Gemini through Spring AI.
- Resume analysis.
- Job matching.
- Skill gap analysis.
- Mock interviews.
- Career assistant.

### File Storage
- Cloudflare R2.
- Private resume and voice recording storage.

## 4. Database Responsibilities

### MySQL
Stores:
- Users
- Candidate profiles
- Recruiter profiles
- Companies
- Jobs
- Applications
- Resume metadata
- Interviews
- Notifications

### PostgreSQL + pgvector
Stores:
- Resume embeddings
- Job description embeddings
- Vector metadata
- Semantic search data

## 5. Security Architecture

- JWT authentication.
- BCrypt password hashing.
- Role-based authorization.
- Service-layer ownership checks.
- Candidate consent-controlled resume access.
- Private object storage.
- Environment-based secrets.

## 6. Deployment Architecture

- Frontend: Vercel.
- Backend: Render.
- MySQL: Oracle MySQL HeatWave.
- PostgreSQL: Supabase.
- File Storage: Cloudflare R2.

Hosting limits and eligibility must be verified before deployment.

## 7. Important Design Principles

- Keep frontend and backend separate.
- Never expose database credentials.
- Never expose private file URLs.
- Derive user identity from authenticated principal.
- Keep AI provider integration replaceable.
- AI recommendations remain advisory.
- Use synthetic data during free-tier AI experimentation.
