# Spring Boot Security

[![CI](https://github.com/kaif77/spring-boot-security/actions/workflows/ci.yml/badge.svg)](https://github.com/kaif77/spring-boot-security/actions/workflows/ci.yml)

A minimal Spring Boot application that demonstrates stateless security with Spring Security and JSON Web Tokens (JWT).

> **Note:** This is a learning project, not production-ready. The login endpoint does not check the password,
> and the application does not yet validate incoming tokens.

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [API](#api)
- [Testing](#testing)
- [Project Structure](#project-structure)
- [Roadmap](#roadmap)
- [Author](#author)

## Features

- Stateless security configuration (no server-side sessions)
- JWT issuing with HMAC SHA-256 and a one-hour expiry
- Signing key supplied through an environment variable and checked at startup
- Unit and integration tests

## Tech Stack

| Component       | Version / Library                  |
|-----------------|------------------------------------|
| Java            | 17 or later                        |
| Spring Boot     | 3.0.13                             |
| Security        | Spring Security                    |
| Tokens          | [java-jwt](https://github.com/auth0/java-jwt) 4.2.2 |
| Database        | H2 (in-memory)                     |
| Build           | Maven (wrapper included)           |

## Getting Started

### Prerequisites

- JDK 17 or later

### Installation

```bash
git clone https://github.com/kaif77/spring-boot-security.git
```

```bash
cd spring-boot-security
```

### Run

Set a signing key:

```bash
export JWT_SECRET="$(openssl rand -base64 48)"
```

Start the application:

```bash
./mvnw spring-boot:run
```

The application runs at `http://localhost:8082`.

## Configuration

| Setting       | Where                    | Description                                      |
|---------------|--------------------------|--------------------------------------------------|
| `JWT_SECRET`  | Environment variable     | Required. Token signing key, at least 32 characters |
| `server.port` | `application.properties` | HTTP port, `8082` by default                     |

## API

### `POST /auth/login`

Issues an access token. This endpoint is public.

```bash
curl -X POST http://localhost:8082/auth/login -H 'Content-Type: application/json' -d '{"email":"user@example.com","password":"demo"}'
```

Response:

```json
{
  "accessToken": "<jwt>"
}
```

Token claims:

| Claim | Description     |
|-------|-----------------|
| `sub` | User ID         |
| `e`   | Email           |
| `a`   | Roles           |
| `exp` | Expiration time |

The user ID and role are currently fixed demo values (`1` and `DEV`).

All other paths except `/` require authentication.

## Testing

```bash
./mvnw test
```

## Project Structure

```
src
├── main
│   ├── java/com/kaif/SpringBootSecurity
│   │   ├── controller   # REST endpoints
│   │   ├── model        # Request and response objects
│   │   └── security     # Security configuration and JWT handling
│   └── resources        # Application properties
└── test                 # Unit and integration tests
```

## Roadmap

- [ ] Verify credentials against stored users
- [ ] Validate incoming tokens with a security filter
- [ ] Add role-based access control

## Author

[kaif77](https://github.com/kaif77)
