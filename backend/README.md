# StreamPOS Backend

Spring Boot REST API scaffold for the StreamPOS modular monolith.

## Requirements

- JDK 21 or later
- No separate Maven installation is needed; use the included Maven Wrapper.

## Run and test

From this directory in PowerShell:

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

The health endpoint is `http://localhost:8080/api/v1/health`. It reports that the
backend process is running; database readiness is not checked yet.

## Structure

Domain packages are under `src/main/java/com/affixtro/streampos`:

- `auth`
- `catalog`
- `inventory`
- `sales`
- `sync`
- `employees`
- `attendance`
- `roster`
- `payroll`
- `reports`
- `common.health`

The domain packages are structure placeholders. Database connectivity, Flyway
migrations, authentication, and authorization are not configured in this step.

## Configuration and secrets

`SERVER_PORT` may be supplied as an operating-system environment variable; the
default is `8080`. `.env.example` lists future configuration names only. Spring
Boot does not load `.env` files automatically, and the database and JWT variables
are not consumed by this scaffold. Do not put real secrets in `.env.example` or
commit a real `.env` file.
