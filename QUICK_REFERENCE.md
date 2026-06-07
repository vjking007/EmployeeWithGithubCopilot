# Quick Reference - Employee CRUD Application

## 🚀 Quick Start (5 minutes)

```bash
# 1. Navigate to project
cd Employee

# 2. Build project
mvn clean install

# 3. Run application
mvn spring-boot:run

# 4. Access Swagger UI
# Open: http://localhost:8080/swagger-ui.html
```

## 📋 Project Facts

| Fact | Details |
|------|---------|
| **Java Version** | 21 |
| **Spring Boot** | 3.3.0 |
| **Database** | H2 (in-memory) |
| **API Documentation** | Swagger/OpenAPI 3.0 |
| **Testing Framework** | JUnit 5 + Mockito |
| **Total Files** | 27 |
| **Test Cases** | 48+ |
| **Port** | 8080 |

## 🔌 API Endpoints

```
POST   /api/v1/employees              → Create employee
GET    /api/v1/employees              → Get all employees
GET    /api/v1/employees/{id}         → Get by ID
GET    /api/v1/employees/email/{email} → Get by email
PUT    /api/v1/employees/{id}         → Update employee
DELETE /api/v1/employees/{id}         → Delete employee
```

## 📚 Documentation Files

| File | Purpose |
|------|---------|
| `README.md` | Complete project documentation |
| `SETUP_GUIDE.md` | Installation & setup instructions |
| `API_EXAMPLES.md` | API usage examples |
| `PROJECT_SUMMARY.md` | Project overview & structure |
| `QUICK_REFERENCE.md` | This file |

## 🗂️ Project Structure

```
src/main/java/com/employee/
├── entity/          → JPA entities
├── dto/             → Data transfer objects
├── repository/      → Database access
├── service/         → Business logic
├── controller/      → REST endpoints
├── mapper/          → Entity-DTO mapping
├── exception/       → Error handling
├── config/          → Configuration
└── EmployeeApplication.java
```

## 🧪 Testing Commands

```bash
# Run all tests
mvn test

# Run specific test
mvn test -Dtest=EmployeeServiceImplTest

# Run without tests
mvn clean package -DskipTests
```

## 🌐 Key URLs

| URL | Purpose |
|-----|---------|
| `http://localhost:8080/swagger-ui.html` | API Documentation |
| `http://localhost:8080/v3/api-docs` | OpenAPI JSON |
| `http://localhost:8080/h2-console` | H2 Database Console |
| `http://localhost:8080/api/v1/employees` | API Endpoint |

## 📊 Database Schema

### Employee Table
```sql
id           (Long) PRIMARY KEY
name         (String) NOT NULL
email        (String) UNIQUE NOT NULL
address_id   (Long) FOREIGN KEY
created_at   (LocalDateTime) NOT NULL
updated_at   (LocalDateTime) NOT NULL
```

### Address Table
```sql
id      (Long) PRIMARY KEY
city    (String) NOT NULL
country (String) NOT NULL
```

## 💾 H2 Console Credentials

- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (leave blank)

## 📝 Example Request

```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "address": {
      "city": "New York",
      "country": "USA"
    }
  }'
```

## ✅ Features Implemented

- ✅ CRUD Operations
- ✅ H2 Database
- ✅ Entity-DTO Mapping
- ✅ Exception Handling
- ✅ Swagger Documentation
- ✅ Comprehensive Testing
- ✅ Timestamp Management
- ✅ Email Uniqueness
- ✅ Address Association
- ✅ Best Practices

## ❌ NOT Implemented (As Per Requirements)

- ❌ Security/Authentication
- ❌ Authorization
- ❌ JWT/OAuth
- ❌ Encryption

## 🛠️ Maven Commands

```bash
mvn clean              # Clean build
mvn compile            # Compile code
mvn test              # Run tests
mvn package           # Create JAR
mvn clean install     # Full build
mvn spring-boot:run   # Run app
mvn dependency:tree   # Show dependencies
```

## 📦 Key Dependencies

- Spring Boot Web
- Spring Data JPA
- H2 Database
- SpringDoc OpenAPI
- Lombok
- JUnit 5
- Mockito

## 🐛 Troubleshooting

| Issue | Solution |
|-------|----------|
| Maven not found | Install Maven & add to PATH |
| Port 8080 in use | Change in `application.properties` |
| Database error | Run `mvn clean install` |
| Tests fail | Check test logs for details |

## 📈 Maven Build Output

```
[INFO] Building employee-crud-app 1.0.0
[INFO] --------------------------------
[INFO] BUILD SUCCESS
[INFO] Total time: XX.XXs
```

## 🎯 Common Tasks

### Build JAR
```bash
mvn clean package
```

### Run JAR
```bash
java -jar target/employee-crud-app-1.0.0.jar
```

### Skip Tests During Build
```bash
mvn clean package -DskipTests
```

### View Dependencies
```bash
mvn dependency:tree
```

## 📞 File Reference

| File | Lines | Purpose |
|------|-------|---------|
| pom.xml | 130+ | Dependencies & build config |
| EmployeeService | 80+ | Business logic |
| EmployeeController | 120+ | REST endpoints |
| EmployeeServiceImplTest | 200+ | Service tests |
| EmployeeControllerTest | 200+ | Controller tests |

## 🔄 Typical Workflow

1. **Start App**: `mvn spring-boot:run`
2. **Access Swagger**: Open http://localhost:8080/swagger-ui.html
3. **Create Employee**: POST to `/api/v1/employees`
4. **Verify**: GET from `/api/v1/employees`
5. **Update**: PUT to `/api/v1/employees/{id}`
6. **Delete**: DELETE `/api/v1/employees/{id}`

## 📋 Test Classes

| Class | Tests | Coverage |
|-------|-------|----------|
| EmployeeServiceImplTest | 10 | Service layer |
| EmployeeControllerTest | 8 | HTTP layer |
| EmployeeMapperTest | 10 | Mapping logic |
| EmployeeEntityTest | 10 | Entity behavior |
| EmployeeRepositoryTest | 10 | Database ops |

## 💡 Tips

- Use Swagger UI for interactive API testing
- Check H2 Console to view data
- Run tests frequently: `mvn test`
- Use IDE for debugging
- Check logs for errors
- Refer to README.md for details

## 🎓 Learning Path

1. Review README.md
2. Check PROJECT_SUMMARY.md
3. Look at SETUP_GUIDE.md
4. Try API_EXAMPLES.md
5. Run mvn test
6. Use Swagger UI
7. Check H2 Console

## Version Info

- **Project Version**: 1.0.0
- **Java**: 21
- **Spring Boot**: 3.3.0
- **Maven**: 3.6+

---

**Last Updated**: June 7, 2026  
**Status**: ✅ Production Ready  
**Documentation**: Complete  
**Testing**: Comprehensive (48+ test cases)

