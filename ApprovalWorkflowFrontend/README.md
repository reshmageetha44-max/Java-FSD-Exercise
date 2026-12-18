# Approval Workflow React Frontend

React 19 + Vite frontend for the Stage 5 Approval Workflow API, based on the uploaded Stage 9 guide.

## Features

- Login and registration
- HttpOnly-cookie authentication (the access token is never stored in localStorage)
- CSRF cookie flow
- Role-based navigation and action permissions for USER, REVIEWER and ADMIN
- Dashboard, request list, filtering, URL-persisted pagination
- Create/edit/submit requests
- Request detail with approve, reject, escalate, assign, close and archive actions
- Admin user management (edit and activate/deactivate)
- Responsive layout, status badges, loading/error states and toast messages

## Requirements

- Node.js 20.19+ or 22.12+ (Node.js 24 LTS is also suitable)
- npm
- A running/deployed Stage 5 Spring Boot Approval Workflow API

## 1. Configure the backend URL

Open `.env` in this project. The default is the Render API URL used in the guide:

```env
API_TARGET=https://approval-workflow-app.onrender.com
```

If your own backend runs locally on port 8080, change it to:

```env
API_TARGET=http://localhost:8080
```

If you deployed your own backend, replace it with your own Render/service URL. Keep the URL as the API origin only; do not append `/api`.

## 2. Install and run (Windows PowerShell)

Open PowerShell in this project folder:

```powershell
cd path\to\approval-workflow-react
node -v
npm.cmd install
npm.cmd run dev
```

Open the local URL printed by Vite (normally `http://localhost:5173`).

If PowerShell blocks `npm.ps1`, use `npm.cmd` exactly as shown above.

## 3. Create a production build

```powershell
npm.cmd run build
npm.cmd run preview
```

The production files are generated in `dist/`.

## Important backend notes

- The backend must expose the API paths documented by the Stage 5 guide under `/api`.
- The frontend expects the Stage 5 response envelope and field names.
- Authentication uses an HttpOnly cookie and the XSRF token cookie. Do not replace this with localStorage token storage.
- The Vite proxy forwards `/api` to `API_TARGET`, and rewrites cookie domains for local development.
- If the API is sleeping on a free hosting tier, its first request may take a while.
- If you use a different backend implementation or changed endpoint/DTO names, update `src/api/endpoints.js` and the relevant page components to match that backend.

## Main structure

```text
approval-workflow-react/
├── .env
├── .gitignore
├── index.html
├── package.json
├── vite.config.js
└── src/
    ├── api/
    ├── auth/
    ├── components/
    ├── hooks/
    ├── pages/
    │   └── admin/
    ├── utils/
    ├── App.jsx
    ├── main.jsx
    └── styles.css
```

## Troubleshooting

- **Cannot reach server:** verify `API_TARGET`, confirm the backend is running, then restart Vite after changing `.env`.
- **401 on protected pages:** sign in again; the session cookie may have expired.
- **403 on POST/PATCH/DELETE:** refresh the app so it can fetch a fresh CSRF cookie; confirm the backend CSRF configuration matches the guide.
- **CORS/cookie problems:** use the included Vite proxy and access the frontend through `http://localhost:5173`, not by opening `index.html` directly.
