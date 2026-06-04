# 🚀 Spring Boot Microservices

Backend microservices architecture with Spring Boot, Kubernetes, and PostgreSQL.

## Architecture

![Spring Boot Microservices Architecture](docs/spring-boot-architecture.png)

## Features
- ✅ RESTful API with clean architecture
- ✅ JWT Authentication
- ✅ PostgreSQL with JPA
- ✅ Docker containerization
- ✅ Kubernetes deployment ready
- ✅ CI/CD pipeline

## Tech Stack
- Java 17
- Spring Boot 3.2
- PostgreSQL 15
- Redis (caching)
- Docker & Kubernetes

## Quick Start

```bash
# Local dev
./mvnw spring-boot:run

# Docker
docker-compose up -d

# Kubernetes
kubectl apply -f k8s/
```

## API Documentation
Swagger UI: http://localhost:8080/swagger-ui.html

## Project Structure
```
src/main/java/com/fadel/
├── controller/    # REST endpoints
├── service/       # Business logic
├── repository/    # Data access
├── model/         # Domain models
├── config/        # Configuration
└── dto/           # Request/Response DTOs
```

## License
MIT
