# CareerPilot AI – Intelligent Job & Resume Assistant

CareerPilot AI is a full-stack, AI-powered career management and recruitment platform designed to help candidates improve their resumes, discover relevant job opportunities, identify skill gaps, and prepare for interviews.

The platform also provides recruiters with tools to manage job postings, review applications, and manage recruitment activities.

## Project Goals

- Help candidates build and improve professional resumes.
- Analyze resumes using AI.
- Match candidates with relevant job opportunities.
- Identify missing skills and recommend improvements.
- Conduct AI-powered mock interviews using text and voice.
- Help recruiters manage jobs and applications.
- Provide administrators with platform management capabilities.

## User Roles

### 1. Candidate
- Register and manage a personal profile.
- Upload PDF and DOCX resumes.
- Analyze resumes using AI.
- Discover relevant job opportunities.
- Track applications.
- Practice text-based and voice-based mock interviews.

### 2. Recruiter / Employer
- Manage company profiles.
- Create and manage job postings.
- Review candidate applications.
- Access candidate resumes subject to consent and authorization.
- Manage recruitment activities.

### 3. Administrator
- Manage users and platform access.
- Monitor platform activities.
- Manage job postings and reported content.
- View administrative reports.

## Technology Stack

### Frontend
- React.js
- JavaScript
- Bootstrap
- Bootstrap Icons
- React Router
- Axios

### Backend
- Java
- Spring Boot
- Spring Security
- JWT Authentication
- Spring AI
- Maven
- REST APIs

### Databases
- MySQL 8 – Main application database
- PostgreSQL – Vector database
- pgvector – Vector similarity search

### AI Integration
- Google Gemini
- Spring AI
- Resume analysis
- Job matching
- Skill gap analysis
- AI mock interviews
- AI career assistant

### File Processing and Storage
- Apache Tika / PDFBox
- Cloudflare R2 private object storage

### Testing
- JUnit 5
- Mockito
- Spring Boot Test
- MockMvc
- React testing
- Postman

### Deployment
- Vercel – Frontend
- Render – Backend
- Oracle MySQL HeatWave – MySQL hosting
- Supabase – PostgreSQL and pgvector
- Cloudflare R2 – Private file storage

*Hosting availability, free-tier limits and service terms will be verified before deployment.*

## Project Architecture

```text
                 USERS
                   |
                   v
          REACT FRONTEND
              (Vercel)
                   |
              REST APIs
                   |
                   v
          SPRING BOOT BACKEND
              (Render)
                   |
       +-----------+-----------+
       |           |           |
       v           v           v
     MySQL     PostgreSQL    Gemini AI
   Main Data    + pgvector   via Spring AI
       |
       v
   Cloudflare R2
   Private Files
```

## Project Structure

```text
careerpilot-ai/
|
|-- careerpilot-backend/
|-- careerpilot-frontend/
|-- docs/
|-- README.md
|-- .gitignore
```

## Development Roadmap

1. Project Foundation
2. Authentication and Security
3. Candidate and Company Profiles
4. Job Management
5. Resume Management
6. AI Resume Analyzer
7. AI Job Matching and Skill Gap Analysis
8. Application and Recruitment Management
9. AI Mock Interview – Text and Voice
10. AI Career Assistant
11. Admin Dashboard and Reporting
12. Testing and Quality Assurance
13. Deployment and Documentation

## Privacy and Security

- Secure authentication and role-based authorization.
- Password hashing using BCrypt.
- Private resume and voice-recording storage.
- Candidate-controlled resume access and consent.
- Secure handling of API keys and environment variables.
- Synthetic/test data for free-tier AI experimentation.
- Real personal data will only be used after suitable privacy protections are established and approved.

AI-generated recommendations are advisory and will not automatically make hiring or rejection decisions.

## Project Status

**Current Phase:** Phase 1 – Project Foundation

Development is being carried out incrementally, with testing and documentation at every stage.

## Developer

**Sagar Kalatre**

GitHub: [SagarKalatre](https://github.com/SagarKalatre)

---

*CareerPilot AI – Building smarter career opportunities with AI.*