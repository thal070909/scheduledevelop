# 일정 관리 앱 (Schedule Management API)

Spring Boot 기반 일정 관리 REST API입니다.
유저별로 일정을 생성/조회/수정/삭제할 수 있으며, Cookie/Session 기반 로그인 인증을 지원합니다.

## 기술 스택

- Java 17, Spring Boot
- Spring Data JPA (JPA Auditing)
- H2 Database
- Cookie/Session 인증

---

## API 명세서

Base URL: `/api`

### 유저 (User)

| 기능 | Method | URL | 인증 | 성공 상태코드 |
|---|---|---|---|---|
| 회원가입 | POST 

---

### 일정 (Schedule)

| 기능 | Method | URL | 인증 | 성공 상태코드 |
|---|---|---|---|---|

---
#### 공통 에러 응답

| 상황 | 상태코드 |
|---|---|

