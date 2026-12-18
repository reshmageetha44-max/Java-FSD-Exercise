# Approval Workflow – Frontend

A responsive web application for managing approval requests, user activities, and approval workflows. Developed using React and Vite, integrated with a Spring Boot REST API.

## Live Deployment

| Component | URL |
|---|---|
| Frontend Application | https://approval-workflow-frontend-nine.vercel.app/login |
| Backend API | https://approval-workflow-backend-tq9b.onrender.com |
| Swagger API Documentation | https://approval-workflow-backend-tq9b.onrender.com/swagger-ui/index.html |
| GitHub Repository | https://github.com/reshmageetha44-max/Java-FSD-Exercise |

## Technologies Used

- React.js
- JavaScript
- Vite
- HTML5
- CSS3
- REST API Integration
- JWT Authentication
- HttpOnly Cookies
- CSRF Protection
- React Router

## Features

- User login and authentication
- Role-based dashboard
- User profile management
- Submit approval requests
- View approval requests
- Track request status
- Approve and reject requests
- Reviewer assignment
- Request escalation
- Request management
- Admin user management
- Integration with Spring Boot backend

## Application Overview

The frontend provides an interactive interface for users, reviewers, and administrators to manage the approval workflow.

- **USER:** Create, submit, and track approval requests.
- **REVIEWER:** Review assigned requests and approve or reject them.
- **ADMIN:** Manage users and oversee approval requests.

Access to features depends on the user's assigned role and backend authorization.

## Project Structure

```text
ApprovalWorkflowFrontend/
│
├── public/
├── src/
│   ├── components/
│   ├── pages/
│   │   ├── admin/
│   │   ├── RequestFormPage.jsx
│   │   └── RequestListPage.jsx
│   ├── utils/
│   ├── styles.css
│   └── ...
│
├── .gitignore
├── index.html
├── package.json
├── package-lock.json
├── vite.config.js
└── README.md
```

## Run Locally

### Prerequisites

- Node.js 20 or later
- npm
- VS Code

### 1. Clone the Repository

```bash
git clone https://github.com/reshmageetha44-max/Java-FSD-Exercise.git
```

### 2. Navigate to Frontend Folder

```bash
cd Java-FSD-Exercise/ApprovalWorkflowFrontend
```

### 3. Install Dependencies

```bash
npm install
```

### 4. Configure Backend API URL

Configure the frontend API base URL using the environment variable expected by the application.

Deployed backend URL:

```text
https://approval-workflow-backend-tq9b.onrender.com
```

### 5. Start Development Server

```bash
npm run dev
```

The frontend runs locally at:

```text
http://localhost:5173
```

### 6. Build for Production

```bash
npm run build
```

The production-ready files are generated inside the `dist` folder.

## Backend Integration

The frontend communicates with the Spring Boot backend through REST APIs.

**Backend API:**  
https://approval-workflow-backend-tq9b.onrender.com

Authentication and security features