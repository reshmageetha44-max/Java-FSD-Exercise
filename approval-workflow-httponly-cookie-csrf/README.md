# Approval Workflow – Backend

A secure REST API for managing approval requests, users, and approval processes, developed using Spring Boot, Java, MongoDB, and Spring Security.

## Live Deployment

| Component | URL |
|---|---|
| Frontend Application | https://approval-workflow-frontend-nine.vercel.app/login |
| Backend API | https://approval-workflow-backend-tq9b.onrender.com |
| Swagger API Documentation | https://approval-workflow-backend-tq9b.onrender.com/swagger-ui/index.html |
| GitHub Repository | https://github.com/reshmageetha44-max/Java-FSD-Exercise |

## Technologies Used

- Java 21
- Spring Boot 3.5.7
- Spring Security
- Spring Data MongoDB
- MongoDB Atlas
- JWT Authentication
- HttpOnly Cookies
- CSRF Protection
- JJWT 0.12.6
- Springdoc OpenAPI
- Maven
- Docker

## Features

- User registration and login
- Secure JWT authentication using HttpOnly cookies
- CSRF protection
- Role-based access control
- User and administrator management
- Create and manage approval requests
- Submit approval requests
- Approve and reject requests
- Assign requests to reviewers
- Escalate requests based on SLA
- Close and archive requests
- Request status tracking
- Global exception handling

## Authentication and Security

- JWT is stored in an HttpOnly cookie named `accessToken`.
- JavaScript cannot directly access the authentication cookie.
- CSRF protection uses the `XSRF-TOKEN` cookie.
- State-changing requests must send the `X-XSRF-TOKEN` header.
- Role-based authorization protects restricted endpoints.

## Database

**Database:** MongoDB Atlas

**Database Name:** `approval_flow_db`

The application uses only two MongoDB collections:

- `users`
- `requests`

SLA information, decisions, user snapshots, and request history are embedded within request documents.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/auth/csrf` | Generate CSRF token |
| POST | `/api/auth/register` | Register user |
| POST | `/api/auth/login` | User login |
| POST | `/api/auth/logout` | User logout |
| GET | `/api/users/me` | Get current user |
| GET | `/api/users` | Get all users (ADMIN) |
| GET | `/api/users/{id}` | Get user by ID |
| PUT | `/api/users/{id}` | Update user |
| PATCH | `/api/users/{id}/active` | Activate/deactivate user |
| POST | `/api/requests` | Create approval request |
| GET | `/api/requests` | Get approval requests |
| GET | `/api/requests/{id}` | Get request details |
| PUT | `/api/requests/{id}` | Update draft request |
| POST | `/api/requests/{id}/submit` | Submit request |
| PATCH | `/api/requests/{id}/assign/{reviewerId}` | Assign reviewer |
| POST | `/api/requests/{id}/approve` | Approve request |
| POST | `/api/requests/{id}/reject` | Reject request |
| POST | `/api/requests/{id}/escalate` | Escalate request |
| POST | `/api/requests/{id}/close` | Close request |
| POST | `/api/requests/{id}/archive` | Archive request |
| DELETE | `/api/requests/{id}` | Soft-delete draft |

## Run Locally

### Prerequisites

- JDK 21 or later
- Maven 3.9 or later
- MongoDB or MongoDB Atlas
- Docker (optional)

### 1. Clone the Repository

```bash
git clone https://github.com/reshmageetha44-max/Java-FSD-Exercise.git
```

### 2. Navigate to Backend Folder

```bash
cd Java-FSD-Exercise/approval-workflow-httponly-cookie-csrf
```

### 3. Configure Environment Variables

For MongoDB Atlas, configure:

```powershell
$env:MONGODB_URI="YOUR_MONGODB_CONNECTION_STRING"
```

Configure a strong JWT secret using the environment variable expected by the application.

Never commit database passwords or JWT secrets to GitHub.

### 4. Run the Application

```powershell
.\mvnw.cmd spring-boot:run
```

The backend runs locally at:

`http://localhost:8080`

### 5. Access Swagger UI

`http://localhost:8080/swagger-ui/index.html`

OpenAPI documentation:

`http://localhost:8080/v3/api-docs`

## Deployment Details

| Configuration | Details |
|---|---|
| Hosting Platform | Render |
| Deployment Type | Docker |
| Java Version | 21 |
| Spring Boot Version | 3.5.7 |
| Database | MongoDB Atlas |
| Git Branch | main |
| Root Directory | `approval-workflow-httponly-cookie-csrf` |

The backend is deployed on Render and connected to MongoDB Atlas through environment variables.

## Frontend Integration

The React frontend is hosted on Vercel and communicates with this Spring Boot backend through REST APIs.

**Frontend:** https://approval-workflow-frontend-nine.vercel.app/login

**Backend:** https://approval-workflow-backend-tq9b.onrender.com

## Project Architecture

The backend follows a layered architecture:

`Controller → Service → Repository → MongoDB`

- **Controller:** Handles HTTP requests and responses.
- **Service:** Contains business logic.
- **Repository:** Handles database operations.
- **Model:** Defines database documents.
- **DTO:** Defines API request and response structures.
- **Security:** Handles authentication, authorization, cookies, and CSRF protection.
- **Exception:** Handles application errors.

## Author

Developed as part of the Java Full Stack Development project.