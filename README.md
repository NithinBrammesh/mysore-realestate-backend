# 🏠 Mysore Real Estate Backend Platform

Production-grade Real Estate backend built with Spring Boot, JWT, PostgreSQL and Docker.

## 🚀 Tech Stack
- Java 17 + Spring Boot 3.2
- Spring Security + JWT
- PostgreSQL + JPA/Hibernate
- Docker + Docker Compose
- Swagger UI

## ✨ Features
- JWT Authentication (Register/Login)
- Role-based access (BUYER/AGENT/ADMIN)
- Property CRUD APIs
- Advanced Search + Filters + Pagination
- Favorites System
- Global Exception Handling
- Dockerized Environment

## 🛠️ Run with Docker
```bash
docker-compose up --build
```

## 📖 API Docs
```
http://localhost:8080/swagger-ui/index.html
```

## 📦 API Endpoints

| Method | URL | Access |
|--------|-----|--------|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |
| GET | /api/properties/search | Public |
| GET | /api/properties/{id} | Public |
| POST | /api/properties | Agent only |
| PUT | /api/properties/{id} | Agent only |
| DELETE | /api/properties/{id} | Agent only |
| POST | /api/favorites/{id} | Buyer only |
| GET | /api/favorites | Buyer only |
