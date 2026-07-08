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
| 회원가입 | POST | `/api/users/signup` | X | 201 Created |
| 로그인 | POST | `/api/users/login` | X | 200 OK |
| 유저 전체 조회 | GET | `/api/users` | O | 200 OK |
| 유저 단건 조회 | GET | `/api/users/{userId}` | O | 200 OK |
| 유저 수정 | PUT | `/api/users/{userId}` | O | 200 OK |
| 유저 삭제 | DELETE | `/api/users/{userId}` | O | 200 OK |



---

### 일정 (Schedule)

| 기능 | Method | URL | 인증 | 성공 상태코드 |
|---|---|---|---|---|
| 일정 생성 | POST | `/api/schedules` | O | 201 Created |
| 일정 전체 조회 | GET | `/api/schedules` | O | 200 OK |
| 일정 단건 조회 | GET | `/api/schedules/{scheduleId}` | O | 200 OK |
| 일정 수정 | PUT | `/api/schedules/{scheduleId}` | O | 200 OK |
| 일정 삭제 | DELETE | `/api/schedules/{scheduleId}` | O | 200 OK |


---
#### 공통 에러 응답

| 상황 | 상태코드 |
|---|---|
| 검증 실패 (비밀번호 8자 미만 등) | 400 Bad Request |
| 로그인 필요 | 401 Unauthorized |
| 존재하지 않는 리소스 조회 | 404 Not Found |

