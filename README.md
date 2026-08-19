# Employee Management System

## Project Overview
Employee Management System is a Spring Boot REST API application that provides employee and user management functionalities with OTP-based email verification. The application uses Spring Security for authentication and MySQL for data storage.

## Features

- User Registration
- Email OTP Verification
- User Authentication
- Employee CRUD Operations
- Input Validation
- Global Exception Handling
- Spring Security Integration
- MySQL Database Connectivity
- RESTful APIs

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- Java Mail Sender

## Project Structure

```
src/main/java/com/tcs/Employee_ms

├── config
├── controller
├── dto
├── entity
├── exception
├── repository
├── service
└── util
```

## Database Configuration

Update `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/USER_DB?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

## Email Configuration

```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

## API Endpoints

### User Registration

```http
POST /api/users/register
```

Request Body

```json
{
  "name": "John",
  "email": "john@gmail.com",
  "password": "password123"
}
```

### Verify OTP

```http
POST /api/users/verify-otp
```

Request Body

```json
{
  "email": "john@gmail.com",
  "otp": "123456"
}
```

### Get All Employees

```http
GET /api/employees
```

### Get Employee By ID

```http
GET /api/employees/{id}
```

### Add Employee

```http
POST /api/employees
```

### Update Employee

```http
PUT /api/employees/{id}
```

### Delete Employee

```http
DELETE /api/employees/{id}
```

## Running the Application

Clone the repository:

```bash
git clone https://github.com/your-username/Employee_ms.git
```

Navigate to project folder:

```bash
cd Employee_ms
```

Build project:

```bash
mvn clean install
```

Run application:

```bash
mvn spring-boot:run
```

Application will start on:

```http
http://localhost:8091
```

## Security

- Basic Authentication enabled using Spring Security.
- Passwords encrypted using PasswordEncoder.
- OTP verification required for account activation.

## Future Enhancements

- JWT Authentication
- Role Based Access Control
- Swagger Documentation
- Pagination and Sorting
- Docker Deployment

## Author

Navya Shree R

GitHub: https://github.com/navyashree8854
