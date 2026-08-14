A distributed Issue Tracking System built using Spring Boot and Spring Cloud
microservices, featuring service discovery, API Gateway routing, inter-service
communication, and individual MySQL databases per service.

---

## Table of Contents

- [Architecture Overview](#architecture-overview)
- [Tech Stack](#tech-stack)
- [Services](#services)
- [Database Structure](#database-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Service URLs](#service-urls)
- [API Documentation (Swagger)](#api-documentation-swagger)
- [Inter-Service Communication](#inter-service-communication)
- [Common Issues & Fixes](#common-issues--fixes)

---

## Architecture Overview

REST Client
│
▼
┌─────────────┐        ┌──────────────────────┐
│ API Gateway │ ──────▶│ Eureka Service Registry│
│  Port 8085  │        │      Port 8761         │
└─────────────┘        └──────────────────────┘
│
├──── /api/users/**    ──▶  User Service    (8081) ──▶ User DB    (MySQL)
│                               │
│                         RestTemplate
│                               │
├──── /api/projects/** ──▶  Project Service (8082) ──▶ Project DB (MySQL)
│                               │
│                         Feign Client
│                               │
└──── /api/issues/**  ──▶  Issue Service   (8083) ──▶ Issue DB   (MySQL)
│
Feign Client


---

## Tech Stack

| Technology              | Purpose                          |
|-------------------------|----------------------------------|
| Java 17                 | Programming Language             |
| Spring Boot 3.x         | Microservice Framework           |
| Spring Cloud            | Cloud-native patterns            |
| Netflix Eureka          | Service Discovery & Registry     |
| Spring Cloud Gateway    | API Gateway & Routing            |
| Spring Data JPA         | ORM & Database Access            |
| MySQL                   | Relational Database              |
| OpenFeign               | Declarative REST Client          |
| RestTemplate            | HTTP Inter-service Communication |
| SpringDoc OpenAPI       | Swagger UI Documentation         |
| Maven                   | Build Tool                       |
| Spring Boot DevTools    | Hot Reload during Development    |

---

## Services

| Service          | Port | Description                              |
|------------------|------|------------------------------------------|
| Eureka Server    | 8761 | Service Registry — all services register here |
| API Gateway      | 8085 | Single entry point — routes all requests |
| User Service     | 8081 | Manages users, roles, authentication     |
| Project Service  | 8082 | Manages projects and project owners      |
| Issue Service    | 8083 | Manages issues, sprints, priorities      |

---

## Database Structure

Each service owns its own database (Database-per-Service pattern).

### `user_db` — User Service

```sql
CREATE TABLE user (
    user_id   INT PRIMARY KEY AUTO_INCREMENT,
    name      VARCHAR(255),
    email     VARCHAR(255),
    password  VARCHAR(255),
    role      TINYINT,
    profile   VARCHAR(255)
);

Service URLs



Service
Direct URL




Eureka Dashboard
http://localhost:8761


API Gateway
http://ui-9dkkfk4.us.deloitte.com:8085


User Service
http://ui-9dkkfk4.us.deloitte.com:8081


Project Service
http://ui-9dkkfk4.us.deloitte.com:8082


Issue Service
http://ui-9dkkfk4.us.deloitte.com:8083


