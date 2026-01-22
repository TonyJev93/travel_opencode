# Task List - Travel Management Service

## Phase 0: Project Setup

- [x] **0.1** Initialize Git repository
- [x] **0.2** Create project directory structure (frontend/, backend/, docs/)
- [x] **0.3** Setup Backend: Spring Boot project with Gradle/Maven
  - Spring Boot 3.x
  - Spring Security
  - Spring Data JPA
  - PostgreSQL driver
  - JWT library (jjwt)
  - Lombok
  - Validation
- [x] **0.4** Setup Frontend: Next.js project with App Router
  - TypeScript
  - Tailwind CSS (optional)
  - Axios or fetch wrapper
- [x] **0.5** Setup PostgreSQL database (local/docker)
- [x] **0.6** Configure environment files (.env, application.yml)

---

## Phase 1: Backend - Auth Domain

### 1.1 Domain & Entity
- [x] **1.1.1** Create `User` entity (id, email, password, role, createdAt, updatedAt)
- [x] **1.1.2** Create `RefreshToken` entity (id, userId, token, expiryDate)
- [x] **1.1.3** Create `Role` enum (USER, ADMIN - extensible)

### 1.2 Repository
- [x] **1.2.1** `UserRepository` (findByEmail, existsByEmail)
- [x] **1.2.2** `RefreshTokenRepository` (findByToken, deleteByUserId)

### 1.3 Security Config
- [x] **1.3.1** Configure `SecurityFilterChain` (stateless, CORS, CSRF disabled)
- [x] **1.3.2** Implement `JwtTokenProvider` (generate, validate, parse)
- [x] **1.3.3** Implement `JwtAuthenticationFilter`
- [x] **1.3.4** Implement `UserDetailsService`
- [x] **1.3.5** Configure `PasswordEncoder` (BCrypt)

### 1.4 Service
- [x] **1.4.1** `AuthService` - register, login, refresh, logout
- [x] **1.4.2** `RefreshTokenService` - create, verify, delete

### 1.5 Controller & DTO
- [x] **1.5.1** `AuthController` (POST /api/auth/register, /login, /refresh, /logout)
- [x] **1.5.2** Request DTOs: RegisterRequest, LoginRequest, RefreshRequest
- [x] **1.5.3** Response DTOs: AuthResponse (accessToken, refreshToken), UserResponse

### 1.6 Exception Handling
- [x] **1.6.1** Global exception handler (`@ControllerAdvice`)
- [x] **1.6.2** Custom exceptions (UserAlreadyExistsException, InvalidTokenException, etc.)

---

## Phase 2: Backend - Trip Domain

### 2.1 Domain & Entity
- [ ] **2.1.1** Create `Trip` entity (id, userId, title, description, startDate, endDate, status, createdAt, updatedAt)
- [ ] **2.1.2** Create `TripStatus` enum (PLANNED, ONGOING, DONE)

### 2.2 Repository
- [ ] **2.2.1** `TripRepository` (findByUserId, findByUserIdAndStatus)

### 2.3 Service
- [ ] **2.3.1** `TripService` - CRUD operations with user ownership validation

### 2.4 Controller & DTO
- [ ] **2.4.1** `TripController` (GET/POST /api/trips, GET/PUT/DELETE /api/trips/{id})
- [ ] **2.4.2** Request DTOs: CreateTripRequest, UpdateTripRequest
- [ ] **2.4.3** Response DTOs: TripResponse, TripListResponse

---

## Phase 3: Backend - Plan Domain

### 3.1 Domain & Entity
- [ ] **3.1.1** Create `DayPlan` entity (id, tripId, dayNumber, date)
- [ ] **3.1.2** Create `PlanItem` entity (id, dayPlanId, place, note, cost, order)

### 3.2 Repository
- [ ] **3.2.1** `DayPlanRepository` (findByTripId, findByTripIdOrderByDayNumber)
- [ ] **3.2.2** `PlanItemRepository` (findByDayPlanId)

### 3.3 Service
- [ ] **3.3.1** `PlanService` - CRUD for day plans and items

### 3.4 Controller & DTO
- [ ] **3.4.1** `PlanController` (GET/POST /api/trips/{id}/plans, PUT/DELETE /api/plans/{id})
- [ ] **3.4.2** Request/Response DTOs for DayPlan and PlanItem

---

## Phase 4: Backend - Record Domain

### 4.1 Domain & Entity
- [ ] **4.1.1** Create `TripRecord` entity (id, tripId, reflection, createdAt, updatedAt)
- [ ] **4.1.2** Create `PhotoMeta` entity (id, recordId, filename, caption, takenAt) - metadata only

### 4.2 Repository
- [ ] **4.2.1** `TripRecordRepository` (findByTripId)
- [ ] **4.2.2** `PhotoMetaRepository` (findByRecordId)

### 4.3 Service
- [ ] **4.3.1** `RecordService` - CRUD for records and photo metadata

### 4.4 Controller & DTO
- [ ] **4.4.1** `RecordController` (GET/POST /api/trips/{id}/records)
- [ ] **4.4.2** Request/Response DTOs for TripRecord and PhotoMeta

---

## Phase 5: Frontend - Setup & Auth

### 5.1 Project Structure
- [ ] **5.1.1** Setup app/ directory structure (auth, main route groups)
- [ ] **5.1.2** Create lib/api.ts (axios instance with interceptors)
- [ ] **5.1.3** Create lib/auth.ts (token storage, refresh logic)
- [ ] **5.1.4** Create types/ (User, Trip, Plan, Record interfaces)

### 5.2 Auth Pages
- [ ] **5.2.1** Login page `/login`
- [ ] **5.2.2** Register page `/register`
- [ ] **5.2.3** Auth context/provider for global auth state

### 5.3 Auth Middleware
- [ ] **5.3.1** Implement route protection (redirect to login if unauthenticated)
- [ ] **5.3.2** Implement token refresh on 401 response

---

## Phase 6: Frontend - Trip Features

### 6.1 Trip Pages
- [ ] **6.1.1** Trip list page `/trips`
- [ ] **6.1.2** Trip detail page `/trips/[id]`
- [ ] **6.1.3** Trip create/edit form

### 6.2 Components
- [ ] **6.2.1** TripCard component
- [ ] **6.2.2** TripForm component
- [ ] **6.2.3** TripStatusBadge component

---

## Phase 7: Frontend - Plan & Record Features

### 7.1 Plan Pages
- [ ] **7.1.1** Itinerary view within trip detail
- [ ] **7.1.2** Day plan create/edit form
- [ ] **7.1.3** Plan item create/edit form

### 7.2 Record Pages
- [ ] **7.2.1** Trip records view within trip detail
- [ ] **7.2.2** Record create/edit form
- [ ] **7.2.3** Photo metadata display

---

## Phase 8: Integration & Testing

- [ ] **8.1** Backend unit tests (Service layer)
- [ ] **8.2** Backend integration tests (Controller layer)
- [ ] **8.3** Frontend component tests
- [ ] **8.4** E2E test setup (optional - Playwright/Cypress)
- [ ] **8.5** API documentation (OpenAPI/Swagger)

---

## Phase 9: Documentation

- [ ] **9.1** Architecture overview document
- [ ] **9.2** Entity relationship diagram (ERD)
- [ ] **9.3** API specification document
- [ ] **9.4** Authentication flow diagram
- [ ] **9.5** Deployment guide

---

## Phase 10: Post-MVP Extensions (Future)

- [ ] Social login (OAuth2 - Google, Kakao)
- [ ] Actual photo upload (S3/Cloud Storage)
- [ ] Trip sharing (public links)
- [ ] Map integration (Google Maps API)
- [ ] Budget tracking & analytics
- [ ] Mobile app (React Native)
- [ ] Push notifications
- [ ] AI trip recommendations

---

## Priority Order

| Priority | Phases | Rationale |
|----------|--------|-----------|
| **P0** | 0, 1 | Foundation - cannot proceed without |
| **P1** | 2, 5 | Core feature + usable frontend |
| **P2** | 3, 6 | Complete trip planning flow |
| **P3** | 4, 7 | Post-trip features |
| **P4** | 8, 9 | Quality & documentation |
| **P5** | 10 | Future enhancements |
