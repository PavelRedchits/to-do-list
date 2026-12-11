# To-Do List — Spring Boot

A simple server-rendered to-do list application with user registration,
personal task management and role-based admin panel.

## Features

- Registration and authentication (Spring Security, BCrypt password hashing)
- Personal task list: add, mark as done, delete, filter by status
- Three roles: `USER`, `ADMIN`, `SUPER_ADMIN`
- Admin panel: view and delete users
- Super admin: promote users to admins, view and delete users and admins
- Server-side rendering with Thymeleaf
- One-command startup with Docker Compose

## Tech stack

| Layer      | Technology                              |
|------------|-----------------------------------------|
| Language   | Java 17                                 |
| Framework  | Spring Boot 3.5 (MVC, Security, Data JPA) |
| Templates  | Thymeleaf + thymeleaf-extras-springsecurity6 |
| Database   | PostgreSQL 16                           |
| Build      | Maven Wrapper                           |
| Runtime    | Docker / Docker Compose                 |

## Quick start (Docker)

Requirements: Docker Desktop (or Docker Engine + Compose plugin).

```bash
1. git clone https://github.com/PavelRedchits/to-do-list.git
2. cd to-do-list
3. cp .env.example .env        # Windows: copy .env.example .env
# set a password in .env -> POSTGRES_PASSWORD

4. docker compose up --build
```

Open http://localhost:8080.

A super admin account is created automatically on the first start:

| Email                  | Password   |
|------------------------|------------|
| `superadmin@todo.local`| `12345678` |

Stop the app:

```bash
docker compose down       # keep database data
docker compose down -v    # stop and wipe the database
```

## Run locally (without Docker)

Requirements: JDK 17 and a running PostgreSQL instance.

1. Create a database, e.g. `todo`.
2. Copy the local config template and fill in your credentials:

```bash
cp src/main/resources/application-local.properties.example \
   src/main/resources/application-local.properties
```

3. Run:

```bash
./mvnw spring-boot:run          # Windows: .\mvnw.cmd spring-boot:run
```

## Configuration

Docker Compose reads values from `.env`:

| Variable            | Description                 | Default |
|---------------------|-----------------------------|---------|
| `POSTGRES_DB`       | Database name               | `todo`  |
| `POSTGRES_USER`     | Database user               | `todo`  |
| `POSTGRES_PASSWORD` | Database password (required)| —       |

Inside the container these are mapped to standard Spring Boot variables:
`SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`.

For local runs use `src/main/resources/application-local.properties`.

