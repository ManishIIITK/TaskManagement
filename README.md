# Task Management System

A production-style Task Management REST API built using Spring Boot following clean architecture and backend best practices.

This project demonstrates how to design scalable and maintainable REST APIs using DTOs, layered architecture, validation, exception handling, pagination, sorting, filtering, auditing, and structured logging.

## Features

- CRUD APIs for task management
- DTO-based request/response handling
- Input validation using Jakarta Validation
- Global exception handling
- Audit fields (`createdAt`, `updatedAt`)
- Pagination support
- Dynamic sorting
- Task filtering by status
- Safe sort field validation
- Structured logging using SLF4J
- H2 in-memory database
- Layered architecture (Controller → Service → Repository)

## Tech Stack

- Java 21 (or your version)
- Spring Boot
- Spring Data JPA
- H2 Database
- Lombok
- Maven
- Jakarta Validation

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/tasks` | Create task |
| GET | `/api/v1/tasks` | Get tasks (pagination, sorting, filtering) |
| GET | `/api/v1/tasks/{id}` | Get task by ID |
| PUT | `/api/v1/tasks/{id}` | Update task |
| PATCH | `/api/v1/tasks/{id}/status` | Update task status |
| DELETE | `/api/v1/tasks/{id}` | Delete task |

## Query Parameters

### Pagination

```http
GET /api/v1/tasks?page=0&size=5
