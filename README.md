# 목적

이 프로젝트는 개인 사용자가
자신의 여행을 "계획 → 실행 → 기록 → 회고"까지
장기적으로 관리하기 위한 웹 서비스다.

실서비스까지 염두에 둔 구조로 설계하되,
MVP 수준부터 단계적으로 확장 가능하도록 한다.

# 핵심 기능 범위(MVP)

아래 기능을 MVP 기준으로 설계하고 구현한다.

1. 회원 관리
- 이메일 + 비밀번호 기반 회원가입 / 로그인
- JWT 기반 인증
- 사용자별 데이터 접근 분리

2. 여행 관리
- 여행 생성 / 수정 / 삭제
- 여행 기간 (시작일 ~ 종료일)
- 여행 상태 (PLANNED, ONGOING, DONE)

3. 여행 계획
- 여행별 일정(Day 단위)
- 일정에 장소 / 메모 / 비용 기록 가능

4. 여행 기록
- 여행 종료 후 회고 텍스트 작성
- 사진은 메타 정보만 관리 (실제 업로드는 제외)

# 기술 스택 제약

다음 기술 스택을 반드시 사용한다.

Front-end:
- Next.js (App Router 기준)
- 인증은 JWT 기반으로 처리

Back-end:
- Spring Boot
- Spring Security
- JWT (Access Token + Refresh Token 분리)

Database:
- PostgreSQL
- JPA 사용 (복잡 쿼리는 QueryDSL 고려)

기타:
- API 기반 아키텍처 (REST)
- Front-end / Back-end 완전 분리

# 인증/인가 요구사항

- Spring Security를 기반으로 인증을 구현한다.
- Access Token은 짧은 만료 시간
- Refresh Token은 DB에 저장한다.
- 사용자 권한(Role)은 확장 가능하게 설계한다.

# 설계 요구사항

다음 기준을 반드시 지킨다.

- 인증(Auth) 도메인과 비즈니스 도메인 분리
- Controller / Service / Domain 책임 분리
- Entity는 도메인 중심으로 설계
- 보안 로직이 Controller에 섞이지 않도록 한다

# 출력 기대물

다음 산출물을 단계적으로 제공한다.

1. 전체 아키텍처 개요
2. 주요 도메인 모델 (Entity)
3. API 명세 (REST 기준)
4. 인증 흐름 설명
5. MVP 이후 확장 방향 제안

