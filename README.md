# To-Do Task Management API

## Description
This is a To-Do Task Management REST API developed using Java 17 and Spring Boot (v3.4+). The application allows users to perform CRUD operations on tasks.
It follows a layered architecture (Controller -> Service -> Repository -> Database) and adheres to best practices such as input validation and global exception handling.

## Tech Stack
- **Java:** 17 (or newer)
- **Framework:** Spring Boot, Spring Data JPA, Spring Web
- **Database:** MySQL
- **Build Tool:** Maven
- **Validation:** Hibernate Validator
- **Documentation:** OpenAPI / Swagger (Bonus)
- **Utilities:** Lombok

## Project Structure
The project leverages the `com.todo.management` base package:
- `controller`: API endpoints managing HTTP request/responses
- `service`: Interfaces defining the business logic layer
- `service.impl`: Class implementations carrying out business logic
- `repository`: Interfaces extending JpaRepository for Database interplay
- `entity`: JPA Domain concepts forming the DB Tables
- `dto`: Data Transfer Objects decoupling API models from internal Entities
- `exception`: Global centralized error handling classes

## Setup Instructions
1. Ensure you have **Java 17+** and **Maven** installed, along with **MySQL** running.
2. Update `application.properties` (under `src/main/resources`) with your MySQL Database Credentials.
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/todo_db?createDatabaseIfNotExist=true
   spring.datasource.username=YOUR_USERNAME
   spring.datasource.password=YOUR_PASSWORD
   ```
3. Run the project from your IDE (e.g., Eclipse/IntelliJ) by executing the `ToDoManagementApplication.java` file, or via the command line using:
   ```bash
   mvn spring-boot:run
   ```
4. The application will start at `http://localhost:8080`.

## API Endpoints

### 1. Create a Task (POST)
- **URL:** `/tasks`
- **Body Example:**
```json
{
  "title": "Complete Backend Assignment",
  "description": "Develop To-Do Task API according to requirements",
  "status": "PENDING",
  "dueDate": "2026-03-02",
  "priority": "HIGH"
}
```

### 2. Get All Tasks (GET)
- **URL:** `/tasks`
- **Notes:** Supports Pagination and Search (Bonus feature).
- **Optional Params:**
  - `status`: PENDING, IN_PROGRESS, COMPLETED
  - `priority`: LOW, MEDIUM, HIGH
  - `page`: Page index (default: 0)
  - `size`: Page items (default: 10)
  - `sort`: Default is `createdAt,desc`

### 3. Get Task By ID (GET)
- **URL:** `/tasks/{id}`

### 4. Update Task (PUT)
- **URL:** `/tasks/{id}`
- **Body Example:** Same as POST request. All validated fields must be respected.

### 5. Delete Task (DELETE)
- **URL:** `/tasks/{id}`

## API Documentation (Swagger/OpenAPI)
Once the server is running, visit:
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON Docs:** `http://localhost:8080/api-docs`
