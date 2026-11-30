# Todo Task API

A Spring Boot REST API for managing todo tasks. This learning project demonstrates a layered application structure, request and response DTOs, persistence with Spring Data JPA, and Jakarta Bean Validation constraints.

## Features

- Create a todo task
- List all todo tasks
- Mark a task as completed
- Delete a task
- Persist tasks in MySQL through Spring Data JPA
- Define a request DTO with blank-value validation constraints

## Technology Stack

- Java 17
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- Jakarta Bean Validation
- MySQL
- Maven Wrapper
- Lombok

## Requirements

- JDK 17 or later
- MySQL Server

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/borseom89/spring-boot-learning-projects.git
cd spring-boot-learning-projects/01-todo-dto-validation
```

### 2. Create the database

The current application configuration points to a MySQL database named `part`. Create it before starting the application:

```sql
CREATE DATABASE part;
```

### 3. Configure the database connection

Open `src/main/resources/application.properties` and set `spring.datasource.url`, `spring.datasource.username`, and `spring.datasource.password` to match your local MySQL setup. Do not commit real credentials to source control.

The project currently enables Hibernate schema updates with `spring.jpa.hibernate.ddl-auto=update` and SQL logging with `spring.jpa.show-sql=true`.

### 4. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS or Linux:

```bash
./mvnw spring-boot:run
```

The API is available at `http://localhost:8080` by default.

## API Reference

All endpoints use the `/api/` base path. The controller currently maps each operation to that same path.

| Method | Endpoint | Input | Purpose |
| --- | --- | --- | --- |
| `POST` | `/api/` | JSON request body | Create a task |
| `GET` | `/api/` | — | Return all tasks |
| `PUT` | `/api/?id={id}` | `id` query parameter | Mark a task as completed |
| `DELETE` | `/api/` | `id` request header | Delete a task |

### Create a task

```http
POST /api/
Content-Type: application/json
```

```json
{
  "task": "Read about Spring Data JPA"
}
```

The create operation returns HTTP `201 Created` with a response DTO.

### List all tasks

```http
GET /api/
```

Returns the task list with HTTP `200 OK`.

### Mark a task as completed

```http
PUT /api/?id=1
```

Pass the task ID as the `id` query parameter. The operation returns HTTP `200 OK` with a status message.

### Delete a task

```http
DELETE /api/
 id: 1
```

Pass the task ID in a request header named `id`. The API returns HTTP `200 OK` when the task is deleted, or HTTP `400 Bad Request` when the ID is not found.

## Project Structure

```text
src/main/java/in/projectX/TodoApp/
├── controller/   # REST endpoint mappings
├── DTO/          # Request and response data transfer objects
├── module/       # JPA TodoTask entity
├── repository/   # Spring Data JPA repository
├── service/      # Task operations and DTO/entity mapping
└── TodoAppApplication.java
```

## Validation Note

`RequestTodoTaskDTO` declares `@NotBlank` and `@NotEmpty` constraints for the task field. The current controller does not annotate the request body with `@Valid`, so Spring does not trigger those constraints during the create request yet. Add `@Valid` to the controller's `@RequestBody` parameter to activate request validation.

## Learning Scope

This project is intended as a small Spring Boot learning example. It provides a starting point for exploring REST controllers, DTOs, service and repository layers, persistence, and request validation.
