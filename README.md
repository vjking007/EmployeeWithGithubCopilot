# Employee CRUD Application

A comprehensive Spring Boot application for managing employees with CRUD operations, built with Java 21, Spring Boot 3.3.0, H2 database, and Swagger documentation.

## Technologies Used

- **Java**: 21
- **Spring Boot**: 3.3.0
- **Spring Data JPA**: For database operations
- **H2 Database**: In-memory database
- **Swagger/OpenAPI**: API documentation
- **Lombok**: Boilerplate code reduction
- **JUnit 5**: Testing framework
- **Mockito**: Mocking framework
- **Maven**: Build tool

## Project Structure

```
src/
├── main/
│   ├── java/com/employee/
│   │   ├── entity/
│   │   │   ├── Employee.java
│   │   │   └── Address.java
│   │   ├── dto/
│   │   │   ├── EmployeeDTO.java
│   │   │   └── AddressDTO.java
│   │   ├── repository/
│   │   │   ├── EmployeeRepository.java
│   │   │   └── AddressRepository.java
│   │   ├── service/
│   │   │   ├── EmployeeService.java
│   │   │   └── EmployeeServiceImpl.java
│   │   ├── controller/
│   │   │   └── EmployeeController.java
│   │   ├── mapper/
│   │   │   └── EmployeeMapper.java
│   │   ├── exception/
│   │   │   ├── EmployeeNotFoundException.java
│   │   │   ├── EmployeeAlreadyExistsException.java
│   │   │   └── GlobalExceptionHandler.java
│   │   ├── config/
│   │   │   └── OpenApiConfig.java
│   │   └── EmployeeApplication.java
│   └── resources/
│       └── application.properties
└── test/
    ├── java/com/employee/
    │   ├── service/
    │   │   └── EmployeeServiceImplTest.java
    │   ├── controller/
    │   │   └── EmployeeControllerTest.java
    │   ├── mapper/
    │   │   └── EmployeeMapperTest.java
    │   ├── entity/
    │   │   └── EmployeeEntityTest.java
    │   └── repository/
    │       └── EmployeeRepositoryTest.java
    └── resources/
        └── application.properties
```

## Database Schema

### Employee Table
- `id` (Long): Primary key, auto-generated
- `name` (String): Employee name (not null)
- `email` (String): Employee email (not null, unique)
- `address_id` (Long): Foreign key to address table
- `created_at` (LocalDateTime): Creation timestamp (not null, updatable: false)
- `updated_at` (LocalDateTime): Last update timestamp (not null)

### Address Table
- `id` (Long): Primary key, auto-generated
- `city` (String): City name (not null)
- `country` (String): Country name (not null)

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+

### Installation

1. Clone or navigate to the project directory:
```bash
cd Employee
```

2. Build the project using Maven:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Base URL
```
http://localhost:8080/api/v1/employees
```

### Endpoints

#### 1. Create Employee
- **Method**: POST
- **URL**: `/api/v1/employees`
- **Request Body**:
```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "address": {
    "city": "New York",
    "country": "USA"
  }
}
```
- **Response**: 201 Created

#### 2. Get Employee By ID
- **Method**: GET
- **URL**: `/api/v1/employees/{id}`
- **Response**: 200 OK with employee data

#### 3. Get All Employees
- **Method**: GET
- **URL**: `/api/v1/employees`
- **Response**: 200 OK with list of employees

#### 4. Update Employee
- **Method**: PUT
- **URL**: `/api/v1/employees/{id}`
- **Request Body**:
```json
{
  "name": "John Updated",
  "email": "john.updated@example.com",
  "address": {
    "city": "Los Angeles",
    "country": "USA"
  }
}
```
- **Response**: 200 OK with updated employee

#### 5. Delete Employee
- **Method**: DELETE
- **URL**: `/api/v1/employees/{id}`
- **Response**: 204 No Content

#### 6. Get Employee By Email
- **Method**: GET
- **URL**: `/api/v1/employees/email/{email}`
- **Response**: 200 OK with employee data

## Swagger/OpenAPI Documentation

Access the Swagger UI at:
```
http://localhost:8080/swagger-ui.html
```

API documentation (OpenAPI JSON):
```
http://localhost:8080/v3/api-docs
```

## H2 Database Console

Access the H2 database console at:
```
http://localhost:8080/h2-console
```

Default credentials:
- **URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (leave blank)

## Testing

### Run All Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=EmployeeServiceImplTest
mvn test -Dtest=EmployeeControllerTest
mvn test -Dtest=EmployeeMapperTest
mvn test -Dtest=EmployeeEntityTest
mvn test -Dtest=EmployeeRepositoryTest
```

### Test Coverage

The application includes comprehensive test cases:

1. **EmployeeServiceImplTest**: Service layer tests with Mockito
   - Create employee (success and duplicate email scenarios)
   - Retrieve employee by ID and email
   - Retrieve all employees
   - Update employee (success, not found, email conflict)
   - Delete employee

2. **EmployeeControllerTest**: REST controller tests
   - CRUD operations via HTTP
   - Response status codes
   - JSON serialization/deserialization

3. **EmployeeMapperTest**: Entity-DTO mapping tests
   - Conversion between entities and DTOs
   - Null handling

4. **EmployeeEntityTest**: Entity tests
   - Entity creation
   - Timestamp management (onCreate, onUpdate)
   - Field setters

5. **EmployeeRepositoryTest**: Repository tests
   - Database operations
   - Custom query methods
   - Unique constraints
   - Timestamp persistence

## Exception Handling

The application implements global exception handling:

- **EmployeeNotFoundException**: Thrown when employee is not found (404)
- **EmployeeAlreadyExistsException**: Thrown when email already exists (409)
- **Global Exception Handler**: Catches all other exceptions (500)

## Key Features

✅ **CRUD Operations**: Complete Create, Read, Update, Delete functionality
✅ **Email Uniqueness**: Ensures each employee has a unique email
✅ **Timestamp Management**: Automatic tracking of created and updated times
✅ **Address Association**: One-to-One relationship between Employee and Address
✅ **Swagger Documentation**: Complete API documentation with OpenAPI 3.0
✅ **Comprehensive Testing**: Unit tests with JUnit 5 and Mockito
✅ **Exception Handling**: Global exception handler with meaningful error messages
✅ **H2 Database**: In-memory database for development and testing
✅ **Lombok**: Reduced boilerplate code with annotations
✅ **Transactional Support**: Proper transaction management

## Configuration

### Application Properties
```properties
# Server
server.port=8080

# H2 Database
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# H2 Console
spring.h2.console.enabled=true

# Swagger
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.api-docs.path=/v3/api-docs
```

## Maven Dependency Management

Key dependencies in pom.xml:
- Spring Boot Starters (web, data-jpa)
- H2 Database
- SpringDoc OpenAPI (Swagger)
- Lombok
- JUnit 5
- Mockito
- Spring Test

## Building and Deploying

### Build JAR
```bash
mvn clean package
```

### Run JAR
```bash
java -jar target/employee-crud-app-1.0.0.jar
```

## Logs

Logs are configured in `application.properties`:
- Root logger: INFO
- Employee package: DEBUG
- Spring Web: DEBUG
- Hibernate SQL: DEBUG

## Best Practices Implemented

✅ Separation of concerns (Controller, Service, Repository layers)
✅ Data Transfer Objects (DTOs) for API contracts
✅ Mapper pattern for entity-DTO conversion
✅ Service interfaces for abstraction
✅ Exception handling with custom exceptions
✅ Transactional consistency
✅ Unit testing with proper mocking
✅ Repository pattern for data access
✅ Lombok for reducing boilerplate code
✅ API documentation with Swagger
✅ Proper HTTP status codes

## Future Enhancements

- Add pagination and sorting for employee list
- Add search functionality
- Implement validation with Jakarta Bean Validation
- Add caching layer (Redis)
- Implement audit logging
- Add batch operations
- Implement soft delete functionality
- Add database migration with Flyway/Liquibase

## License

This project is provided as-is for educational purposes.

## Support

For issues or questions, please contact the Technical Lead.

