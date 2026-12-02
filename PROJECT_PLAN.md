# Digital Library Management System

## Entities

1. User
2. Book
3. IssuedBook
4. Reservation
5. Contact

## Relationships

- One User can issue many books.
- One Book can be issued many times.
- One User can reserve many books.
- One Book can have many reservations.
- One User can send many contact messages.

## Modules

### Admin
- Login
- Manage Books
- Manage Users
- View Issued Books
- Manage Fines

### User
- Register
- Login
- Search Books
- Browse Books
- Issue Book
- Return Book
- Reserve Book
- Contact Admin

Final Decision (No More Changes)

From this point onward, we will follow one fixed order.

Phase 1 ✅
Project Setup
Database Connection
Packages
Phase 2 ✅
Database Design
Entity Relationships
Phase 3

Create Entities in this exact order:

1. User
2. Book
3. IssuedBook
4. Reservation
5. Contact
Phase 4
Repository Layer
Phase 5
Service Layer
Phase 6
Controller Layer
Phase 7
HTML + Thymeleaf
Phase 8
Testing
GitHub
README