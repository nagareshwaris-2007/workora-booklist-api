# Booklist REST API

A REST API built using Java and Spring Boot to manage a collection of books.

## Technologies Used
- Java 17+
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven

## Run the Application

```bash
cd booklist/booklist
.\mvnw.cmd spring-boot:run
```

The application runs at `http://localhost:8080`.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/books` | Get all books |
| GET | `/api/books/{id}` | Get a book by ID |
| GET | `/api/books?author=name` | Search books by author |
| POST | `/api/books` | Add a new book |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |

## Example: Add a Book

```bash
curl -i -X POST http://localhost:8080/api/books -H "Content-Type: application/json" -d "{\"title\":\"The Alchemist\",\"author\":\"Paulo Coelho\",\"publishedYear\":1988,\"genre\":\"Fiction\"}"
```

## Example: Get All Books

```bash
curl http://localhost:8080/api/books
```

## Validation
- Title is required and limited to 200 characters.
- Author is required and limited to 120 characters.
- Genre is required and limited to 60 characters.
- Published year must be valid and cannot be in the future.
- Invalid requests return HTTP 400.

## Testing
Run the Workora checker from the task folder:

```bash
java Check.java
```

All 10 checks passed.

## Author
Java Development Internship – Workora