
# CareerPilot AI – Database Architecture

## 1. Database Strategy

CareerPilot AI uses two separate databases.

1. MySQL 8 – Primary relational database.
2. PostgreSQL + pgvector – AI vector database.

Each database has a separate responsibility.

## 2. MySQL – Main Application Database

Database name: careerpilot_db

Stores the platform's transactional and relational data.

### Planned Tables

| Table | Responsibility |
|---|---|
| users | Authentication and user roles |
| candidate_profiles | Candidate information |
| recruiter_profiles | Recruiter information |
| companies | Employer details |
| jobs | Job postings |
| resumes | Resume metadata |
| applications | Job applications |
| interviews | Interview records |
| interview_questions | Interview questions |
| interview_responses | Candidate answers |
| notifications | User notifications |
| audit_logs | Important platform activities |

## 3. PostgreSQL – Vector Database

Database name: careerpilot_vectors

Extension: pgvector 1.0.0

Stores AI-generated vector embeddings.

### Planned Data

- Resume embeddings
- Job description embeddings
- Skill embeddings
- Embedding metadata

### Purpose

Semantic similarity search between:

- Candidate resumes
- Job descriptions
- Required skills
- Candidate skill profiles

## 4. Database Separation

MySQL:
- User information
- Job information
- Applications
- Resume metadata
- Interview records

PostgreSQL:
- AI embeddings
- Vector similarity search
- Semantic retrieval metadata

## 5. Database Security

- Database credentials stored in environment variables.
- Separate database users for application access.
- No public exposure of database credentials.
- Backend controls database access.
- Avoid storing unnecessary personal information in vector metadata.

## 6. Local Development Databases

MySQL:
careerpilot_db

PostgreSQL:
careerpilot_vectors

PostgreSQL extension:
vector

## 7. Important Design Rule

MySQL remains the source of truth for application records.

PostgreSQL stores searchable vector representations.

The backend coordinates both databases.

Database tables, relationships, indexes and migrations will be finalized before implementation.
