# 📚 Digital Library Management System

A full-stack Digital Library Management System developed using **Java, Spring Boot, Hibernate, Spring Data JPA, MySQL, and REST APIs**.

This application helps manage library operations such as book management, user registration, book issuing and returning, reservations, fines, and administrative activities.

---

## 📌 Table of Contents

1. About the Project
2. Features
3. Technologies Used
4. Project Architecture
5. Project Structure
6. Modules
7. Database Design
8. Prerequisites
9. Installation and Setup
10. Database Configuration
11. Running the Application
12. API Endpoints
13. API Testing
14. Authentication and Security
15. Future Improvements
16. Author

---

## 1. About the Project

The Digital Library Management System is designed to simplify and automate daily library operations.

The system provides functionality for administrators and users to manage books, track issued books, handle reservations, and manage fines.

The backend follows a layered architecture using Spring Boot, making the application modular, maintainable, and easier to extend.

### Project Objectives

- Automate library management operations.
- Maintain book and user records.
- Manage book issuing and returning.
- Handle book reservations.
- Track library fines.
- Provide secure user authentication.
- Expose REST APIs for application operations.

---

## 2. Features

### 👤 User Management
- User registration.
- User login.
- User information management.
- User record retrieval.

### 📖 Book Management
- Add new books.
- View all available books.
- Search and retrieve book details.
- Update book information.
- Delete book records.

### 📚 Issue and Return Management
- Issue books to users.
- View issued books.
- Return issued books.
- Track issue status.

### 📌 Reservation Management
- Reserve books.
- View reservation records.
- Maintain user-book reservation details.

### 💰 Fine Management
- View all fines.
- Retrieve fine details.
- Mark fines as paid.
- Delete fine records.

### 🛡️ Admin Management
- Admin dashboard.
- View total books.
- View total users.
- View issued books.
- View reservations.
- View contact messages.
- Track pending fines.

### 🔐 Security
- Spring Security integration.
- JWT-based authentication.
- Password encryption using PasswordEncoder.
- Role-based authorization.

---

## 3. Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Spring Boot 3.5.3 | Backend Framework |
| Spring MVC | Web Layer |
| Spring Data JPA | Database Operations |
| Hibernate | ORM Framework |
| MySQL | Relational Database |
| Spring Security | Application Security |
| JWT | Token-Based Authentication |
| REST APIs | Backend Communication |
| Thymeleaf | Template Engine |
| HTML & CSS | Frontend |
| Maven | Dependency Management |
| Postman | API Testing |
| Git & GitHub | Version Control |

---

## 4. Project Architecture

The application follows a layered architecture.

```text
             CLIENT / POSTMAN
                    |
                    |
              REST CONTROLLERS
                    |
                    |
                SERVICE LAYER
                    |
                    |
              REPOSITORY LAYER
                    |
                    |
                SPRING DATA JPA
                    |
                    |
                 HIBERNATE
                    |
                    |
                MYSQL DATABASE
```

### Explanation

**1. Controller Layer**
- Handles incoming HTTP requests.
- Defines REST API endpoints.
- Sends responses to clients.

**2. Service Layer**
- Contains business logic.
- Processes application operations.
- Communicates with repositories.

**3. Repository Layer**
- Handles database operations.
- Uses Spring Data JPA.
- Performs CRUD operations.

**4. Entity Layer**
- Represents database tables.
- Defines entity relationships.

**5. Database Layer**
- Stores users, books, reservations, issued books, fines, and contact records.

---

## 5. Project Structure

```text
library-management-system/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/suraj/library/
│   │   │       │
│   │   │       ├── config/
│   │   │       │   ├── JwtAuthenticationFilter.java
│   │   │       │   ├── PasswordEncoderConfig.java
│   │   │       │   └── SecurityConfig.java
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   ├── AdminController.java
│   │   │       │   ├── AuthController.java
│   │   │       │   ├── BookController.java
│   │   │       │   ├── UserController.java
│   │   │       │   ├── IssuedBookController.java
│   │   │       │   ├── ReservationController.java
│   │   │       │   ├── FineController.java
│   │   │       │   └── ContactController.java
│   │   │       │
│   │   │       ├── dto/
│   │   │       ├── entity/
│   │   │       ├── exception/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       │
│   │   │       └── LibraryManagementSystemApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       └── templates/
│   │
│   └── test/
│
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## 6. Main Modules

| Module | Description |
|---|---|
| Authentication | User registration and login |
| Book Management | Add, update, view and delete books |
| User Management | Manage user records |
| Issue Management | Issue and return books |
| Reservation | Manage book reservations |
| Fine Management | Track and update fines |
| Admin Dashboard | Display library statistics |
| Contact Management | Store contact messages |

---

## 7. Database Design

**Database Name:** `library_management_system`

### Main Entities

1. User
2. Book
3. IssuedBook
4. Reservation
5. Fine
6. Contact

### Entity Relationships

- One user can issue multiple books.
- One book can have multiple issue records over time.
- One user can create multiple reservations.
- One book can have multiple reservations.
- One user can send multiple contact messages.

Hibernate and Spring Data JPA are used for database persistence and entity relationship management.

---

## 8. Prerequisites

Before running this project, install the following:

- Java JDK 17 or above.
- MySQL Server 8.0 or compatible version.
- IntelliJ IDEA / Eclipse / VS Code.
- Git.
- Postman (optional, for API testing).

Check Java installation:

```bash
java -version
```

Check Maven:

```bash
mvn -version
```

---

## 9. Installation and Setup

### Step 1: Clone the Repository

```bash
git clone https://github.com/student-suraj/library-management-system.git
```

### Step 2: Navigate to Project Directory

```bash
cd library-management-system
```

### Step 3: Open the Project

Open the project in IntelliJ IDEA, Eclipse, or VS Code.

Wait for Maven to download the required dependencies.

---

## 10. Database Configuration

### Step 1: Start MySQL Server

Start your MySQL service.

### Step 2: Create Database

Execute the following SQL query:

```sql
CREATE DATABASE library_management_system;
```

### Step 3: Configure Database Connection

Open:

`src/main/resources/application.properties`

Configure your local MySQL credentials:

```properties
spring.application.name=library-management-system

spring.datasource.url=jdbc:mysql://localhost:3306/library_management_system
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

server.port=8080
```

Replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.

**Important:** Keep your actual database password and JWT signing secret private. Never commit real credentials to a public GitHub repository. Use environment variables or local configuration outside version control.

The application currently contains a JWT signing key in its source code. Replace it with a securely managed external secret before deploying or sharing a production build.

---

## 11. Running the Application

### Option 1: Using IntelliJ IDEA

1. Open the project.
2. Locate `LibraryManagementSystemApplication.java`.
3. Right-click the file.
4. Select Run.

### Option 2: Using Maven

Execute:

```bash
mvn clean install
```

Then:

```bash
mvn spring-boot:run
```

### Option 3: Using Maven Wrapper on Windows

```bash
mvnw.cmd spring-boot:run
```

### Application URL

```text
http://localhost:8080
```

### Swagger API Documentation

```text
http://localhost:8080/swagger-ui/index.html
```

---

## 12. API Endpoints

Base URL:

```text
http://localhost:8080
```

### Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register user |
| POST | /api/auth/login | User login |

### Book APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/books | Add book |
| GET | /api/books | Get all books |
| GET | /api/books/{id} | Get book by ID |
| PUT | /api/books/{id} | Update book |
| DELETE | /api/books/{id} | Delete book |

### User APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/users | Register user |
| GET | /api/users | Get all users |
| GET | /api/users/{id} | Get user by ID |
| DELETE | /api/users/{id} | Delete user |

### Issued Book APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/issued-books | Issue a book |
| GET | /api/issued-books | Get issued books |
| PUT | /api/issued-books/{id}/return | Return a book |

### Reservation APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/reservations | Reserve a book |
| GET | /api/reservations | Get reservations |

### Fine APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/fines | Get all fines |
| GET | /api/fines/{id} | Get fine by ID |
| PUT | /api/fines/{id}/pay | Mark fine as paid |
| DELETE | /api/fines/{id} | Delete fine |

### Contact APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/contact | Save contact message |
| GET | /api/contact | Get contact messages |

### Admin APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/admin/dashboard | Get dashboard statistics |

---

## 13. API Testing

Postman can be used to test the REST APIs.

Testing steps:

1. Start the Spring Boot application.
2. Open Postman.
3. Enter the API URL.
4. Select the appropriate HTTP method.
5. Add request body when required.
6. Send the request.
7. Verify the response.

For protected APIs, provide the JWT token in the Authorization header:

```text
Authorization: Bearer YOUR_JWT_TOKEN
```

Swagger UI is also available for API documentation and testing.

---

## 14. Authentication and Security

The application uses:

- Spring Security for request authorization.
- JWT for token-based authentication.
- PasswordEncoder for password hashing.
- A custom JWT authentication filter.
- Role-based access control for protected endpoints.

The login API returns a JWT token after successful authentication.

Use the token when accessing protected endpoints.

---

## 15. Future Improvements

Possible future enhancements include:

- Email notifications.
- Book search and advanced filtering.
- Online fine payment integration.
- Book availability notifications.
- Docker deployment.
- Cloud hosting.
- Automated unit and integration testing.
- Improved reporting and analytics.
- CI/CD pipeline integration.

---

## 16. Author

**Suraj Kumar**

Java Full Stack Developer

- Location: Jaipur, Rajasthan, India
- GitHub: https://github.com/student-suraj
- Email: surajkumar.tech32@gmail.com

---

## ⭐ Support

If you find this project useful, consider giving this repository a star!

Thank you for visiting my project.

