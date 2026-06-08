# 🚀 Spring Boot Microservices

Backend microservices architecture with Spring Boot, Kubernetes, and PostgreSQL. Clean architecture with JWT auth, caching, and CI/CD pipeline.

![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2-6DB33F?logo=spring-boot)
![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-15-4169E1?logo=postgresql)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?logo=docker)
![Kubernetes](https://img.shields.io/badge/Kubernetes-Ready-326CE5?logo=kubernetes)

## ✨ Features

- 🏗️ **Clean Architecture** — Controller → Service → Repository pattern
- 🔐 **JWT Authentication** — Stateless token-based auth
- 🗃️ **PostgreSQL + JPA** — Database with Spring Data JPA
- ⚡ **Redis Caching** — Response caching for performance
- 🐳 **Docker Ready** — Multi-stage Dockerfile
- ☸️ **K8s Deployment** — Production-ready Kubernetes manifests
- 📊 **API Docs** — Swagger UI integration
- 🔄 **CI/CD Pipeline** — Automated build and deploy

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Database | PostgreSQL 15 |
| Cache | Redis |
| ORM | Spring Data JPA |
| Auth | Spring Security + JWT |
| API Docs | Swagger / OpenAPI |
| Container | Docker + Kubernetes |
| Build | Maven |

## 🚀 Quick Start

```bash
# Local dev
./mvnw spring-boot:run

# Docker
docker-compose up -d

# Kubernetes
kubectl apply -f k8s/
```

## 📁 Project Structure

```
src/main/java/com/fadel/
├── controller/    # REST endpoints
├── service/       # Business logic
├── repository/    # Data access (JPA)
├── model/         # Domain entities
├── config/        # Configuration classes
└── dto/           # Request/Response DTOs
```

## 📄 License

MIT
