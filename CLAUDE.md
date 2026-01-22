# Project Rules for AI Assistant

## Task Tracking Rule (MANDATORY)

When any task from TASK.md is completed:
1. Update TASK.md by changing `- [ ]` to `- [x]` for the completed item
2. This applies to all phases and sub-tasks
3. Sync at the end of each phase or when tasks are explicitly completed

## Source of Truth

- **TASK.md**: Project progress tracking
- **README_ENG.md**: Technical specifications and architecture
- **README.md**: Original requirements (Korean)

## Tech Stack Reference

- Backend: Spring Boot 3.x, Spring Security, JPA, PostgreSQL
- Frontend: Next.js 14 (App Router), TypeScript, React 18
- Auth: JWT (Access + Refresh Token)
- API: REST

## Development Commands

```bash
# Start PostgreSQL
docker-compose up -d

# Backend
cd backend && ./gradlew bootRun

# Frontend  
cd frontend && npm run dev
```
