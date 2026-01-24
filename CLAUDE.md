# Project Rules for AI Assistant

## Task Tracking Rule (MANDATORY)

When any task from TASK.md is completed:
1. Update TASK.md by changing `- [ ]` to `- [x]` for the completed item
2. This applies to all phases and sub-tasks
3. Sync at the end of each phase or when tasks are explicitly completed

## Auto-Commit Rule (MANDATORY)

When a complete phase is finished:
1. Create atomic commits following conventional commit style (detected from git log)
2. Split commits logically by domain/concern (separate commits for separate phases)
3. Include descriptive commit messages with:
   - Type and scope: `feat(backend):`, `docs:`, etc.
   - Summary of what was implemented
   - List of key components/endpoints in commit body
4. Update TASK.md in a separate commit
5. Push all commits to remote immediately

**Commit pattern for this project:**
- Language: English
- Style: Semantic (Conventional Commits)
- Format: `type(scope): description`
- Examples: `feat(backend): add trip domain layer`, `docs: update task progress`

**This rule applies to ALL future sessions and ALL AI assistants working on this project.**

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
