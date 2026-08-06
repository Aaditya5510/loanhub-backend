# LoanHub Backend

Manage multiple loans, EMI schedules, payments, and financial insights with a production-oriented Spring Boot backend.

## Features

- JWT Authentication
- User & Profile Management
- Multi-Loan Management
- Automatic Loan Number Generation
- EMI Calculation
- Loan Amortization Calculation
- Payment Recording
- Dashboard & Financial Insights
- Input Validation
- Global Exception Handling
- Swagger (OpenAPI) Documentation
- Docker Support

## Tech Stack

**Java 21 • Spring Boot • Spring Security • JWT • MySQL • Spring Data JPA • Hibernate • Maven • Swagger (OpenAPI) • Docker**

## Architecture

```text
Client
   │
   ▼
Controller
   │
   ▼
Service
   │
   ▼
Repository
   │
   ▼
MySQL
```

- Layered Architecture
- Request & Response DTOs
- Entity ↔ DTO Mapping
- JWT Authentication
- Global Exception Handling

## Run Locally

```bash
git clone https://github.com/Aaditya5510/loanhub-backend.git

cd loanhub-backend

docker compose up --build
```

## Live Demo

**Backend API**

https://loanhub-backend-production.up.railway.app

**Swagger UI**

https://loanhub-backend-production.up.railway.app/swagger-ui/index.html

## Roadmap

- Role-Based Access Control (RBAC)
- Unit & Integration Testing
- Audit Logging
- Redis Caching
  

