# Task 2 – Spring Boot REST API

This project is a REST API application created using Spring Boot.
It provides CRUD operations for managing products.

## Technologies
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Swagger / OpenAPI

## Application startup
The application is started by running the `Task2Application` class.
Spring Boot starts an embedded server on port 8080.

## Swagger UI
Swagger UI is available at:
http://localhost:8080/swagger-ui/index.html

## API Endpoints

- POST `/api/v1/products` – create product
- GET `/api/v1/products` – get all products
- GET `/api/v1/products/{id}` – get product by id
- PUT `/api/v1/products/{id}` – update product
- DELETE `/api/v1/products/{id}` – delete product

## Exception handling
If a product does not exist, the API returns HTTP 404 with error message.

## Database
The application uses H2 in-memory database.

H2 console:
http://localhost:8080/console  
JDBC URL:jdbc:h2:mem:testdb

## Screenshots
Screenshots showing application structure, Swagger UI, CRUD operations and database are included in the repository.
