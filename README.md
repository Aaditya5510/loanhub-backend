# LoanHub Backend

Manage multiple loans, EMI schedules, payments, and financial insights with a production-oriented Spring Boot backend.

## Features

* JWT Authentication
* User & Profile Management
* Multi-Loan Management
* EMI Schedule Management
* Payment Recording
* Dashboard & Financial Insights
* Input Validation
* Global Exception Handling
* RESTful APIs
* Swagger (OpenAPI) Documentation
* Docker Support
* Railway Deployment

## Tech Stack

**Java 21 • Spring Boot • Spring Security • JWT • MySQL • Spring Data JPA • Hibernate • Maven • Swagger (OpenAPI) • Docker • Railway**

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

### Engineering Practices

* Layered Architecture
* DTO-based Request & Response Models
* Entity ↔ DTO Mapper Layer
* JWT Authentication
* Global Exception Handling
* Request Validation
* Clean Package Structure
* REST API Best Practices

## Run Locally

```bash
git clone https://github.com/Aaditya5510/loanhub-backend.git

cd loanhub-backend

docker compose up --build
```

## Live Deployment

**Backend API**

```
https://loanhub-backend-production.up.railway.app
```

**Swagger UI**

```
https://loanhub-backend-production.up.railway.app/swagger-ui/index.html
```

**OpenAPI Docs**

```
https://loanhub-backend-production.up.railway.app/v3/api-docs
```

## Roadmap

## Roadmap

- Role-Based Access Control (RBAC)
- Unit & Integration Testing
- Audit Logging
- Redis Caching
  

