# Enterprise Task Manager API

A secure, enterprise-grade Task Management REST API built using Spring Boot and JWT authentication.

This project demonstrates clean architecture, layered design, secure API development, and controlled business logic enforcement.

---

## 🚀 Features

- User Registration & Login (JWT-based authentication)
- Secure Task Creation & Management
- Task Ownership Validation (User Isolation)
- Controlled Status Transitions (Business Rule Enforcement)
- Soft State Management
- DTO Pattern Implementation
- Custom Exception Handling
- Transactional Service Layer
- Stateless Security Configuration

---

## 🏗️ Architecture

Controller → Service → Repository  
DTO ↔ Mapper ↔ Entity  
Spring Security + JWT Filter  
MongoDB for persistence  

---

## 🔐 Authentication Flow

1. Register user  
2. Login to receive JWT token  
3. Send token in header:
   

### 4️⃣ Access Protected Task Endpoints

After successful login, include the JWT token in the request header:

Authorization: Bearer <your_token>

Example using Postman or cURL:

GET /api/tasks/{id}
Header:
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...

All task-related endpoints require a valid JWT token.
Requests without a valid token will return:

401 Unauthorized


## 📌 API Endpoints

### Auth

POST /auth/register  
POST /auth/login  

### Tasks (Protected)

POST /api/tasks  
GET /api/tasks/{id}  
PUT /api/tasks/{id}  
PATCH /api/tasks/{id}/status  
PATCH /api/tasks/{id}/cancel  
PATCH /api/tasks/{id}/complete  

---

## 🧠 Business Logic Highlights

- Default task status: CREATED
- Valid transitions:
  - CREATED → IN_PROGRESS
  - IN_PROGRESS → COMPLETED
  - Any → CANCELLED
- Users can only access their own tasks
- All endpoints secured using JWT

---

## 🛠️ Tech Stack

- Java 17+
- Spring Boot
- Spring Security
- JWT
- MongoDB
- Maven

---

## ▶️ How To Run

1. Clone the repository
2. Configure MongoDB connection
3. Set JWT secret in `application.properties`
4. Run the application

---

## 👤 Author

**Raj**

