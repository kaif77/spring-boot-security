# Spring Boot Security

![CI](https://github.com/kaif77/spring-boot-security/actions/workflows/ci.yml/badge.svg)

A small demo of stateless Spring Security with JWT issuing.

> **Demo only.** `/auth/login` does not check the password, and incoming tokens are not yet verified,
> so no token grants access to protected endpoints. Do not use it as is in production.

## Stack

- Java 17 or later
- Spring Boot 3.0 (Web, Security, Data JPA, Thymeleaf)
- [java-jwt](https://github.com/auth0/java-jwt) for signing tokens
- H2 and Lombok

## Run

Set a signing key of at least 32 characters, then start the app:

```bash
export JWT_SECRET="$(openssl rand -base64 48)"
```

```bash
./mvnw spring-boot:run
```

The app listens on http://localhost:8082.

## Try it

```bash
curl -X POST http://localhost:8082/auth/login -H 'Content-Type: application/json' -d '{"email":"user@example.com","password":"demo"}'
```

The response is `{"accessToken":"..."}`. The token is signed with HMAC SHA-256, expires after one hour,
and carries the user id (`sub`), email (`e`) and roles (`a`).

## Endpoints

| Path          | Access                 |
|---------------|------------------------|
| `/`           | Public (no handler)    |
| `/auth/login` | Public                 |
| Anything else | Authentication required |

## Test

```bash
./mvnw test
```

## Next steps

- Verify the password against stored users
- Add a filter that validates incoming tokens

## Author

[kaif77](https://github.com/kaif77)
