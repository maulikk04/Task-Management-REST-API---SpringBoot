# 📝 Task Management REST API

A backend service built with **Spring Boot** and **MongoDB**. This API provides a secure environment for users to manage projects and tasks while giving administrators oversight of the entire platform.

---

## 📡 API Endpoints

### 🔐 Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/auth/register` | Register a new account |
| `POST` | `/api/auth/login` | Login to receive a JWT Token |

### 📁 Project Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/projects` | Create a new project |
| `GET` | `/api/projects` | Get all projects owned by the logged-in user |
| `PUT` | `/api/projects/{id}` | Update project details |
| `DELETE` | `/api/projects/{id}` | Delete a project and its tasks |

### ⚖️ Task Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/api/projects/{projectId}/tasks` | Add a task to a project |
| `GET` | `/api/projects/{projectId}/tasks` | List tasks with Pagination & Sorting |
| `GET` | `/api/projects/{projectId}/tasks/{taskId}` | Get specific task details |
| `PUT` | `/api/projects/{projectId}/tasks/{taskId}` | Update of task fields |
| `DELETE` | `/api/projects/{projectId}/tasks/{taskId}` | Delete a specific task |

> **Pagination Example:**
> ```
> GET /api/projects/{projectId}/tasks?page=0&size=5&sortBy=dueDate
> ```

### 👑 Admin Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/api/admin/users` | View all registered users |
| `GET` | `/api/admin/projects` | View every project on the platform |

> **Pagination Examples:**
> ```
> GET /api/admin/users?page=0&size=10
> GET /api/admin/projects?page=0&size=20
> ```

---

## 🛠️ Technical Implementation

### 🛡️ Security & JWT

Stateless authentication is handled via **JWT**. Every protected request must include a `Bearer` token in the Authorization header. The system enforces strict **Data Ownership** — users cannot access resources belonging to others even if they hold a valid token.

### 👥 Role-Based Access Control (RBAC)

Using `@PreAuthorize`, the API distinguishes between `ROLE_USER` and `ROLE_ADMIN`. While users manage their own data, the Admin Controller is locked down so only authorized staff can view system-wide data.

### 📢 Global Error Handling

A centralized **Global Exception Handler** manages all errors. Instead of raw stack traces, users receive clean, structured JSON responses

### 📊 Pagination & Sorting

All list endpoints support dynamic query parameters to handle high volumes of data efficiently:

| Parameter | Description | Example |
|-----------|-------------|---------|
| `page` | Page index (starts at `0`) | `page=0` |
| `size` | Number of records per page | `size=10` |
| `sortBy` | Field to sort by | `sortBy=createdAt` |

### ✅ Data Validation

Uses **Jakarta Validation** to verify data at the entry point. This ensures every task and project has the required fields and correct formats before touching the database.

---

## 🚀 Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 17 & Spring Boot 3 | Core framework |
| MongoDB Atlas | NoSQL Database |
| Spring Security & JWT | Authentication & Authorization |
| Lombok | Code simplification |
