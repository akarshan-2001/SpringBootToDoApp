# Spring Boot ToDo App

REST API for todo CRUD. Spring Boot 4.2.1, Spring Data JPA, H2 in-memory DB, Spring Security Basic Auth.

## Run

Requires JDK 21.

```bash
./mvnw spring-boot:run
```

- API: [http://localhost:8080](http://localhost:8080)
- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- H2 console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)  
  JDBC URL: `jdbc:h2:mem:mytodoDB` · user: `admin` · password: `1234`

These URLs require HTTP Basic. Browser login user: `springSecurityAdmin` · password: `1234`.

Data is lost when the app stops.

## Latest: Spring Security basic

Commit `SpringSecurity basic implementation` (`adfe919`) adds `spring-boot-starter-security` and a demo user in `application.properties`:

- `spring.security.user.name=springSecurityAdmin`
- `spring.security.user.password=1234`

Every request now needs HTTP Basic. Missing or bad credentials return `401`.

```bash
curl -u springSecurityAdmin:1234 http://localhost:8080/api/v1/my-todo/get-all
```

`SecurityConfig` is not registered as a Spring bean (`@Configurable`, and `filterChain` has no `@Bean`), so the custom chain is unused. Boot default security is what runs: HTTP Basic and form login are on, CSRF stays on. `GET` with Basic Auth works. `POST` / `PUT` / `DELETE` with Basic Auth still return `401` because CSRF rejects the call before login is applied.

## Todo fields

| Field | Rules |
| --- | --- |
| `id` | Generated. Omit on create. |
| `tittle` | Required. 3–100 chars. Letters, numbers, spaces, `.,'!?-` only. |
| `isComplete` | Boolean. |
| `createdDate` | ISO date, e.g. `2026-12-24`. |
| `email` | Optional. Must be a valid email, max 120 chars. |
| `priority` | Optional. Integer `1`–`5`. |

Use `tittle`, not `title`. Responses also include `complete`.

Create and update use `@Valid`. Invalid bodies return `400`.

## API

Base path: `/api/v1/my-todo`

| Method | Path | Result |
| --- | --- | --- |
| `POST` | `/create` | `201` created todo |
| `GET` | `/get-by-id/{id}` | `200` todo, or `404` |
| `GET` | `/get-all` | `200` list |
| `GET` | `/get-by-status/{status}` | `200` list (`true` / `false`) |
| `GET` | `/get-by-mail/{email}` | `200` list |
| `PUT` | `/update-by-id/{id}` | `200` updated todo, or `404` |
| `DELETE` | `/delete-by-id/{id}` | `200` `Deleted` |
| `POST` | `/test` | `Im alive` |

`PUT` replaces `tittle`, `isComplete`, `createdDate`, `email`, and `priority`.

```bash
curl -u springSecurityAdmin:1234 -X POST http://localhost:8080/api/v1/my-todo/create \
  -H "Content-Type: application/json" \
  -d '{"tittle":"Learn Spring Boot","isComplete":false,"createdDate":"2026-12-24","email":"a@example.com","priority":3}'

curl -u springSecurityAdmin:1234 -X PUT http://localhost:8080/api/v1/my-todo/update-by-id/1 \
  -H "Content-Type: application/json" \
  -d '{"tittle":"Learn Spring Boot","isComplete":true,"createdDate":"2026-12-24","email":"a@example.com","priority":4}'
```

Those write calls currently fail with `401` until CSRF is disabled in a working `SecurityFilterChain`.

## Notes

- Delete returns `Deleted` even if the id does not exist.
- Demo routes under `/api/to-do` only echo request data. They do not persist todos.
- Unauthenticated API calls return `401`. Use `-u springSecurityAdmin:1234`.
- H2 console still uses DB user `admin` / `1234` after the Spring Security login.
