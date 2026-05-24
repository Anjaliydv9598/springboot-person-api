# README.md

```md id="8y3kqp"
# Spring Boot Person API

This is a simple Spring Boot REST API project created for learning backend development using Java, Spring Boot, JPA, and PostgreSQL.

The project performs basic CRUD operations on person data and includes login functionality, email search, update operations, and exception handling.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Lombok
- Postman

## Features

- Save person details
- Find person by ID
- Find person by email
- Update email
- Login using email and password
- Exception handling
- REST API testing using Postman

## Project Structure

- controller
- service
- repository
- entity
- exception

## Database Configuration

Update your database details inside:

src/main/resources/application.properties

Example:

spring.datasource.url=jdbc:postgresql://localhost:5432/person_api
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update

## API Endpoints

### Save Person

POST /api/person

### Find By ID

GET /api/person?rol=1

### Find By Email

GET /api/person/getEmail?email=test@gmail.com

### Update Email

PUT /api/person/email?rol=1&newEmail=new@gmail.com

### Login

GET /api/person/login?email=test@gmail.com&password=123

## Run The Project

1. Clone the repository
2. Open the project in IntelliJ IDEA or Eclipse
3. Configure PostgreSQL database
4. Run PersonApiApplication.java
5. Test APIs using Postman

## Author

Anjali Yadav
```
