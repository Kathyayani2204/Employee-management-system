# Employee Management System

A full-stack Employee Management System built with **Spring Boot** (backend) and **React** (frontend). Supports employee records, department management, leave requests, and role-based authentication using JWT.

## Features

- 🔐 JWT-based authentication with role-based access control (ADMIN / EMPLOYEE)
- 👥 Employee CRUD operations (create, view, update, delete)
- 🏢 Department management
- 📅 Leave request system with overlap detection and date validation
- 🔒 Passwords hashed with BCrypt
- 🌐 RESTful API with global exception handling

## Tech Stack

**Backend**
- Java 17
- Spring Boot 3.2.5
- Spring Security + JWT (jjwt)
- Spring Data JPA / Hibernate
- MySQL

**Frontend**
- React (Vite)
- React Router
- Axios

## Project Structure

```
employee-management-system/
├── backend/
│   └── ems-backend/
│       ├── src/main/java/com/example/ems/
│       │   ├── config/          # Security configuration
│       │   ├── controller/      # REST controllers
│       │   ├── dto/             # Data transfer objects
│       │   ├── entity/          # JPA entities
│       │   ├── exception/       # Custom exceptions & handlers
│       │   ├── repository/      # Spring Data repositories
│       │   ├── security/        # JWT utilities & filters
│       │   └── service/         # Business logic
│       └── src/main/resources/
│           └── application.properties.example
└── frontend/
    └── src/
        ├── api/                 # Axios instance
        ├── components/          # Reusable components (ProtectedRoute)
        ├── context/             # Auth context
        └── pages/                # Login, EmployeeList, LeaveForm
```

## Setup Instructions

### Prerequisites
- Java 17+
- Node.js 18+
- MySQL 8.0+
- Maven

### 1. Database Setup

Create the database and tables using `backend/ems-backend/schema.sql`:

```bash
mysql -u root -p < backend/ems-backend/schema.sql
```

### 2. Backend Setup

```bash
cd backend/ems-backend
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Edit `application.properties` with your own MySQL credentials and a JWT secret:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ems_db
spring.datasource.username=root
spring.datasource.password=your_password_here

jwt.secret=your_base64_secret_here
jwt.expiration=86400000
```

Run the backend:

```bash
mvn spring-boot:run
```

Backend runs at `http://localhost:8080`.

### 3. Frontend Setup

```bash
cd frontend
npm install
npm run dev
```

Frontend runs at `http://localhost:5173`.

### 4. Create an Admin User

Insert an admin user directly into the database with a BCrypt-hashed password (never store plain-text passwords):

```sql
INSERT INTO employees (name, email, password, role, department_id, salary, date_joined)
VALUES ('Admin User', 'admin@ems.com', '<bcrypt_hash_here>', 'ADMIN', 1, 90000, CURDATE());
```

## API Endpoints

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/api/auth/login` | Authenticate and receive JWT | Public |
| GET | `/api/employees` | List all employees | Authenticated |
| GET | `/api/employees/{id}` | Get employee by ID | Authenticated |
| POST | `/api/employees` | Create employee | Authenticated |
| PUT | `/api/employees/{id}` | Update employee | Authenticated |
| DELETE | `/api/employees/{id}` | Delete employee | ADMIN only |
| POST | `/api/leave-requests/{employeeId}` | Apply for leave | Authenticated |
| PUT | `/api/leave-requests/{id}/approve` | Approve leave request | Authenticated |

## Security Notes

- `application.properties` is git-ignored — never commit real credentials. Use `application.properties.example` as a template.
- Passwords are hashed with BCrypt before storage; plain-text passwords are never compared directly.
- CORS is configured to allow only the frontend origin (`http://localhost:5173`) by default — update this for production deployments.

## License

This project was built for educational purposes.
