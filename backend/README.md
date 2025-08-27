# Gym Management Backend (Spring Boot + GraphQL)

This is the backend service for the Gym Management app.  
It exposes a GraphQL API for authentication, members, and workout plans.

---

## 🚀 Quick Start

### Prerequisites
- Java 21 (or compatible version)
- Maven 3.9+
- Docker (optional, if running via Docker Compose)

### Run locally
```bash
cd backend
./mvnw spring-boot:run

### Run with Docker
docker compose up backend

### Run all unit tests
cd backend
./mvnw test

### Run a specific test
./mvnw -Dtest=UserServiceTest test

### Authentication
1. Uses JWT-based authentication
2. Register/login via GraphQL mutations
3. Token required for protected queries

## Example
# mutation {
#   login(email: "demo@gym.com", password: "password123") {
#     token
#   }
# }

#Authorization: Bearer <JWT_TOKEN>




