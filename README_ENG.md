# Travel Management Service

Personal travel management web service covering the full lifecycle: **Plan → Execute → Record → Reflect**

## Project Overview

| Aspect | Description |
|--------|-------------|
| **Goal** | Long-term personal travel management |
| **Architecture** | Production-ready, MVP-first approach |
| **API Style** | REST, fully decoupled frontend/backend |

---

## MVP Feature Scope

### 1. User Management
- Email + password registration/login
- JWT-based authentication
- User-scoped data isolation

### 2. Trip Management
- CRUD operations for trips
- Date range (start ~ end)
- Status enum: `PLANNED`, `ONGOING`, `DONE`

### 3. Trip Planning
- Day-by-day itinerary per trip
- Each day: places, notes, costs

### 4. Trip Records
- Post-trip reflection text
- Photo metadata only (no actual uploads in MVP)

---

## Tech Stack

### Frontend
| Technology | Notes |
|------------|-------|
| Next.js | App Router |
| Auth | JWT-based |

### Backend
| Technology | Notes |
|------------|-------|
| Spring Boot | Main framework |
| Spring Security | Auth/authz |
| JWT | Access + Refresh token separation |

### Database
| Technology | Notes |
|------------|-------|
| PostgreSQL | Primary DB |
| JPA | ORM |
| QueryDSL | Complex queries (optional) |

---

## Authentication Requirements

| Requirement | Implementation |
|-------------|----------------|
| Framework | Spring Security |
| Access Token | Short expiry |
| Refresh Token | Stored in DB |
| Roles | Extensible design |

---

## Design Constraints

- **Domain separation**: Auth domain vs Business domain
- **Layer responsibility**: Controller / Service / Domain
- **Entity design**: Domain-centric
- **Security isolation**: No security logic in Controllers

---

## Expected Deliverables

1. Architecture overview
2. Domain models (Entities)
3. API specification (REST)
4. Authentication flow documentation
5. Post-MVP extension roadmap

---

## Project Structure (Recommended)

```
travel/
├── frontend/                 # Next.js App Router
│   ├── app/
│   │   ├── (auth)/          # Auth pages (login, register)
│   │   ├── (main)/          # Protected routes
│   │   └── api/             # API routes (if needed)
│   ├── components/
│   ├── lib/
│   │   └── auth.ts          # JWT handling
│   └── types/
│
├── backend/                  # Spring Boot
│   └── src/main/java/
│       └── com/travel/
│           ├── auth/        # Auth domain
│           │   ├── controller/
│           │   ├── service/
│           │   ├── domain/
│           │   └── dto/
│           ├── trip/        # Trip domain
│           │   ├── controller/
│           │   ├── service/
│           │   ├── domain/
│           │   └── dto/
│           ├── plan/        # Planning domain
│           ├── record/      # Record domain
│           └── config/      # Security, JWT config
│
└── docs/
    ├── api/                 # API specs
    └── architecture/        # Design docs
```

---

## Quick Reference

### Trip Status Flow
```
PLANNED → ONGOING → DONE
```

### Auth Token Flow
```
Login → Access Token (short) + Refresh Token (DB)
       ↓
Request with Access Token
       ↓
Expired? → Use Refresh Token → New Access Token
```

### API Endpoints (Draft)

| Domain | Method | Endpoint | Description |
|--------|--------|----------|-------------|
| Auth | POST | `/api/auth/register` | Register |
| Auth | POST | `/api/auth/login` | Login |
| Auth | POST | `/api/auth/refresh` | Refresh token |
| Trip | GET | `/api/trips` | List trips |
| Trip | POST | `/api/trips` | Create trip |
| Trip | GET | `/api/trips/{id}` | Get trip |
| Trip | PUT | `/api/trips/{id}` | Update trip |
| Trip | DELETE | `/api/trips/{id}` | Delete trip |
| Plan | GET | `/api/trips/{id}/plans` | Get itinerary |
| Plan | POST | `/api/trips/{id}/plans` | Add day plan |
| Record | GET | `/api/trips/{id}/records` | Get records |
| Record | POST | `/api/trips/{id}/records` | Add record |
