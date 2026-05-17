# KNKF Records API — Startup Guide

## Prerequisites

| Tool | Check | Install |
|------|-------|---------|
| Java 21 | `java -version` | `brew install openjdk@21` or [sdkman.io](https://sdkman.io) |
| Docker Desktop | `docker -v` | [docker.com/products/docker-desktop](https://www.docker.com/products/docker-desktop) |

Maven is bundled — no separate install needed.

---

## Start

```bash
# 1. Start the database
docker compose up -d

# 2. Start the app
./mvnw spring-boot:run
```

App runs at `http://localhost:8743`.  
First run downloads dependencies (~1 min). Subsequent runs are fast.

---

## Stop

```bash
# Stop the app
Ctrl+C

# Stop the database
docker compose down
```

---

## Useful commands

```bash
# Run tests
./mvnw test

# Build without running
./mvnw package

# Check database is up
docker compose ps

# Connect to the database directly
docker compose exec postgres psql -U knkf -d knkf_records
# or from host:
psql -h localhost -p 5433 -U knkf -d knkf_records
```

---

## Troubleshooting

**`Connection refused` on startup**  
The database isn't running. Run `docker compose up -d` first.

**`Port 5432 already in use`**  
Something else is using Postgres. Stop it, or change the port in `docker-compose.yml` and `application.properties`.

**`./mvnw: Permission denied`**  
Run `chmod +x mvnw` once.
