# Spring Boot Student Management System with Spring Security

A backend REST API project built using **Spring Boot** and **Spring Security** to demonstrate **database-based authentication**, **password encryption**, and **role-based authorization**.

This project focuses on understanding **Spring Security core concepts** using **session-based authentication (without JWT)**.

---

## 🚀 Features

### 🔐 Authentication & Security
- User registration (signup)
- Password encryption using **BCrypt**
- Database-based authentication using `UserDetailsService`
- Role-based authorization (`USER`, `ADMIN`)
- Method-level security using `@PreAuthorize`
- HTTP Basic authentication (session-based)

### 📚 Student Management
- Add student (ADMIN only)
- View all students (USER & ADMIN)
- Update student (ADMIN only)
- Delete student (ADMIN only)

---

## 🛠 Tech Stack

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- Maven

---

## 🧱 Project Architecture

controller
├── AuthController // User registration
└── StudentController // Student CRUD APIs

service
├── UserService
└── StudentService

security
└── CustomUserDetailsService

entity
├── AppUser
└── Student

repository
├── UserRepository
└── StudentRepository

yaml
Copy code

---

## 🔑 Roles & Access Control

| Role  | Access |
|------|--------|
| USER | View students |
| ADMIN | Add, update, delete students |

Authorization is enforced using **method-level security** with `@PreAuthorize`.

---

## 🔄 Security Flow

1. User registers via `/auth/register`
2. Password is encrypted using **BCrypt**
3. User data is stored in the database
4. Spring Security loads users using `UserDetailsService`
5. Access is granted or denied based on roles

---

## 📌 API Endpoints

### 🔓 Public
- `POST /auth/register` → Register a new user

### 🔐 Secured
- `GET /students` → View all students (USER, ADMIN)
- `POST /students/add` → Add student (ADMIN)
- `PUT /students/{id}` → Update student (ADMIN)
- `DELETE /students/{id}` → Delete student (ADMIN)

---

## 🧪 Testing

APIs are tested using **Postman**:
- Registration → No Auth
- Secured APIs → Basic Auth (username & password)

---

## ⚠️ Note

This project uses **session-based authentication** and **does not include JWT**.  
JWT can be added as a future enhancement to convert the project into a stateless authentication system.

---

## 📈 Future Enhancements

- JWT-based authentication
- Refresh tokens
- Global exception handling
- Swagger/OpenAPI integration
- User profile management

---

## 👨‍💻 Author

**Vedant Zape**  
Backend Developer | Java | Spring Boot  

---

## ⭐ Feedback

Feel free to fork the repository, raise issues, or suggest improvements.
