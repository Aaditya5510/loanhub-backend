# LoanHub Backend

Manage multiple loans, EMI schedules, payments, and financial insights with a Spring Boot backend.

## Features

- JWT Authentication
- User & Profile Management
- Multi-Loan Management
- Automatic EMI Schedule Generation
- Payment Recording
- Dashboard & Financial Insights
- Swagger API Documentation
- Docker Support

## Tech Stack

**Java 21 • Spring Boot • Spring Security • JWT • MySQL • Spring Data JPA • Hibernate • Maven • Swagger • Docker**

## Architecture

```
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
- Entity ↔ DTO Mapper Layer
- JWT Authentication & Global Exception Handling

## Run Locally

```bash
git clone https://github.com/Aaditya5510/loanhub-backend.git

cd loanhub-backend

docker compose up --build
```

## API Documentation

After starting the application:

```
http://localhost:8080/swagger-ui/index.html
```

## Roadmap

- Role-Based Access Control (RBAC)
- Railway Deployment
- Documentation Improvements
