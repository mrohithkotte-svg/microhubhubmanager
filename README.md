# 🚀 MicroHub Manager

### Full-Stack Web Application | React.js | Java | Spring Boot

## 📌 Overview

MicroHub Manager is a full-stack web application built using React.js and Java-based backend services.

The application provides user registration, authentication, and a modular dashboard with user management and profile functionality.

It follows a separated frontend and backend architecture, with API-based communication between the application components.

## ✨ Features

### 🔐 User Authentication
- User registration.
- User login.
- Input validation.
- JWT-based authentication.
- Token storage using LocalStorage.
- Logout functionality.

### 📊 User Dashboard
- Dynamic dashboard interface.
- User information retrieval.
- Menu-based navigation.
- Modular component rendering.

### 👥 User Management
- Dedicated UserManager component.
- User management interface.

### 👤 User Profile
- Dedicated profile component.
- Profile section within the dashboard.

### ⚡ API Integration
- REST API communication.
- Backend authentication endpoints.
- Loading progress indicators.
- API response handling.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| React.js | Frontend development |
| JavaScript | Application logic |
| Vite | Frontend build tool |
| CSS | Interface styling |
| Java | Backend development |
| Spring Boot | Backend services |
| Maven | Dependency and build management |
| REST APIs | Frontend-backend communication |
| JWT | Authentication |

## 🏗️ Architecture

```text
MicroHub Manager
│
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   │   ├── Home.jsx
│   │   │   ├── Profile.jsx
│   │   │   ├── UserManager.jsx
│   │   │   └── ProgressBar.jsx
│   │   │
│   │   ├── App.jsx
│   │   ├── App.css
│   │   └── main.jsx
│   │
│   └── package.json
│
└── backend/
    ├── coreservices/
    └── gateway/
```

## 🔄 Application Workflow

1. Users access the login or registration interface.
2. New users can create an account.
3. Existing users authenticate using their credentials.
4. The frontend communicates with backend authentication services.
5. Successful authentication returns a JWT.
6. The application stores the token and redirects users to the dashboard.
7. The dashboard retrieves user information and displays available modules.
8. Users can navigate to profile and user management sections.
9. Users can log out to clear their stored session token.

## 🎯 Project Highlights

- Full-stack application development.
- React component-based architecture.
- Java backend service integration.
- JWT authentication workflow.
- REST API integration.
- Dynamic dashboard development.

## 👨‍💻 Author

**Mani Rohith**

GitHub: [@mrohithkotte-svg](https://github.com/mrohithkotte-svg)

---

⭐ Exploring full-stack development through practical software projects.
