# Library Management System

A REST API for managing a library system with books, members, and borrowing records.

## Technologies Used

- Java 17, Spring Boot 3.5.6, Spring Data JPA, H2 Database, Docker, Maven

## Features

- Book management (CRUD operations)
- Member registration and management
- Book borrowing and return system
- Input validation and error handling
- Business rules (can't borrow unavailable books, can't delete borrowed books, etc.)
- Dockerized application

## API Endpoints

**Books:** `/api/books`
- GET - Get all books
- GET `/{id}` - Get book by ID
- POST - Create book
- PUT `/{id}` - Update book
- DELETE `/{id}` - Delete book

**Members:** `/api/members`
- GET - Get all members
- GET `/{id}` - Get member by ID
- POST - Create member
- PUT `/{id}` - Update member
- DELETE `/{id}` - Delete member

**Borrow Records:** `/api/records`
- GET - Get all records (filter by `?bookId=` or `?memberId=`)
- GET `/{id}` - Get record by ID
- POST - Borrow a book
- PUT `/{id}/return` - Return a book

## Running the Application

### Locally
```bash
./mvnw spring-boot:run
```

### With Docker
```bash
./mvnw clean package
docker-compose up --build
```
Application runs at: http://localhost:8080

## Example usage

Create a book:
POST http://localhost:8080/api/books
{
    "title": "1984",
    "author": "George Orwell",
    "isbn": "9780451524935",
    "publicationYear": 1949
}

Borrow a book:
POST http://localhost:8080/api/records
{
    "bookId": 1,
    "memberId": 1
}