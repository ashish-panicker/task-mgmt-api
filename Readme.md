# Task Management System (Mini Jira)

## Summary

The **Task Management System** is a full-stack practice project designed to demonstrate **production-ready Spring Boot REST API development** with a **React frontend** (to be added later).

The backend exposes a clean set of RESTful APIs to manage tasks with support for:

* Task creation and updates
* Status-based workflow (`TODO → IN_PROGRESS → DONE`)
* Priority management
* Validation and global exception handling
* Swagger/OpenAPI documentation
* Comprehensive testing (JPA, Service, Controller)

This project is ideal for:

* Learning layered architecture
* Practicing REST API design
* Teaching Spring Boot in a structured way
* Interview preparation

---

## Tech Stack

### Backend

* Java 17+
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Bean Validation (Jakarta)
* Springdoc OpenAPI (Swagger)
* JUnit 5, Mockito

### Frontend (Planned)

* React
* Axios
* Tailwind CSS
* React Testing Library

---

## API Base URL

```text
http://localhost:8080/api/tasks
```

---

 API Endpoints

---

### Create Task

**Endpoint**

```http
POST /api/tasks
```

**Request Body**

```json
{
  "title": "Prepare Spring Boot Demo",
  "description": "Create REST API with validation",
  "priority": "HIGH"
}
```

**Validation Rules**

* `title`: required, max 100 characters
* `description`: optional, max 500 characters
* `priority`: required (`LOW | MEDIUM | HIGH`)

**Success Response (201 CREATED)**

```json
{
  "id": 1,
  "title": "Prepare Spring Boot Demo",
  "description": "Create REST API with validation",
  "status": "TODO",
  "priority": "HIGH",
  "createdAt": "2026-02-09T10:30:15",
  "updatedAt": "2026-02-09T10:30:15"
}
```

---

### Get All Tasks

**Endpoint**

```http
GET /api/tasks
```

**Success Response (200 OK)**

```json
[
  {
    "id": 1,
    "title": "Prepare Spring Boot Demo",
    "description": "Create REST API with validation",
    "status": "TODO",
    "priority": "HIGH",
    "createdAt": "2026-02-09T10:30:15",
    "updatedAt": "2026-02-09T10:30:15"
  }
]
```

---

### Get Task by ID

**Endpoint**

```http
GET /api/tasks/{id}
```

**Success Response (200 OK)**

```json
{
  "id": 1,
  "title": "Prepare Spring Boot Demo",
  "description": "Create REST API with validation",
  "status": "TODO",
  "priority": "HIGH",
  "createdAt": "2026-02-09T10:30:15",
  "updatedAt": "2026-02-09T10:30:15"
}
```

**Error Response (404 NOT FOUND)**

```json
{
  "timestamp": "2026-02-09T10:35:12",
  "status": 404,
  "error": "Task not found with id: 1"
}
```

---

### Get Tasks by Status

**Endpoint**

```http
GET /api/tasks/status/{status}
```

**Path Variable**

```text
status = TODO | IN_PROGRESS | DONE
```

**Success Response (200 OK)**

```json
[
  {
    "id": 2,
    "title": "Write Tests",
    "description": "Add controller tests",
    "status": "IN_PROGRESS",
    "priority": "MEDIUM",
    "createdAt": "2026-02-09T11:00:00",
    "updatedAt": "2026-02-09T11:10:00"
  }
]
```

---

### Get Tasks by Priority

**Endpoint**

```http
GET /api/tasks/priority/{priority}
```

**Path Variable**

```text
priority = LOW | MEDIUM | HIGH
```

**Success Response (200 OK)**

```json
[
  {
    "id": 3,
    "title": "Fix Bugs",
    "description": "Resolve validation issues",
    "status": "TODO",
    "priority": "HIGH",
    "createdAt": "2026-02-09T12:00:00",
    "updatedAt": "2026-02-09T12:00:00"
  }
]
```

---

### Update Task

**Endpoint**

```http
PUT /api/tasks/{id}
```

**Request Body**

```json
{
  "title": "Prepare Spring Boot Demo",
  "description": "Add Swagger and testing",
  "status": "IN_PROGRESS",
  "priority": "HIGH"
}
```

**Success Response (200 OK)**

```json
{
  "id": 1,
  "title": "Prepare Spring Boot Demo",
  "description": "Add Swagger and testing",
  "status": "IN_PROGRESS",
  "priority": "HIGH",
  "createdAt": "2026-02-09T10:30:15",
  "updatedAt": "2026-02-09T11:45:00"
}
```

---

### Delete Task

**Endpoint**

```http
DELETE /api/tasks/{id}
```

**Success Response**

```http
204 NO CONTENT
```

---

## Swagger Documentation

Swagger UI is available at:

```text
http://localhost:8080/swagger-ui.html
```

Features:

* Interactive API testing
* Auto-generated schemas
* Validation rules displayed
* Enum dropdowns for status & priority

---

## Testing Coverage

* **JPA Tests**: Repository & entity mapping
* **Service Tests**: Business logic with Mockito
* **Controller Tests**: REST endpoints with MockMvc

This ensures **full test pyramid coverage**.

