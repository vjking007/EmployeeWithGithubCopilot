# Employee CRUD Application - Setup Guide

## Prerequisites Installation

### 1. Install Java 21

#### Windows:
1. Download Java 21 JDK from [Oracle](https://www.oracle.com/java/technologies/downloads/) or use [Amazon Corretto](https://aws.amazon.com/corretto/)
2. Run the installer and follow the instructions
3. Verify installation:
   ```bash
   java -version
   javac -version
   ```

#### macOS (using Homebrew):
```bash
brew tap homebrew/cask-versions
brew install java21
```

#### Linux (Ubuntu/Debian):
```bash
sudo apt update
sudo apt install openjdk-21-jdk
```

### 2. Install Maven 3.6+

#### Windows:
1. Download from [Apache Maven](https://maven.apache.org/download.cgi)
2. Extract to a folder (e.g., `C:\Program Files\Apache\maven`)
3. Add to System Environment Variables:
   - Create `MAVEN_HOME`: `C:\Program Files\Apache\maven`
   - Add to `PATH`: `%MAVEN_HOME%\bin`
4. Verify installation:
   ```bash
   mvn -version
   ```

#### macOS (using Homebrew):
```bash
brew install maven
```

#### Linux (Ubuntu/Debian):
```bash
sudo apt update
sudo apt install maven
```

### 3. Verify Setup

```bash
java -version
javac -version
mvn -version
```

All commands should return version information without errors.

## Project Setup

### Step 1: Navigate to Project Directory
```bash
cd G:\AI Code_2026June\Backend\Employee
```

Or on Mac/Linux:
```bash
cd ~/path/to/Employee
```

### Step 2: Build the Project
```bash
mvn clean install
```

This will:
- Download all dependencies
- Compile the source code
- Run all tests
- Package the application

### Step 3: Run the Application

#### Option A: Using Maven
```bash
mvn spring-boot:run
```

#### Option B: Using JAR file
```bash
mvn clean package
java -jar target/employee-crud-app-1.0.0.jar
```

The application will start on `http://localhost:8080`

### Step 4: Access the Application

1. **Swagger UI**: http://localhost:8080/swagger-ui.html
2. **H2 Console**: http://localhost:8080/h2-console
   - JDBC URL: `jdbc:h2:mem:testdb`
   - Username: `sa`
   - Password: (leave blank)
3. **API Docs**: http://localhost:8080/v3/api-docs

## IDE Setup

### IntelliJ IDEA

1. Open IntelliJ IDEA
2. Click "File" → "Open"
3. Select the `Employee` folder
4. Click "Open as Project"
5. Wait for Maven to index the project
6. Right-click on `pom.xml` → "Run Maven" → "clean install"

### VS Code

1. Install extensions:
   - Extension Pack for Java
   - Spring Boot Extension Pack

2. Open the `Employee` folder in VS Code
3. Wait for Maven to index
4. Run Terminal → "mvn clean install"

### Eclipse

1. Click "File" → "Import"
2. Select "Maven" → "Existing Maven Projects"
3. Click "Browse" and select the `Employee` folder
4. Click "Finish"
5. Right-click on project → "Run As" → "Maven install"

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test
```bash
mvn test -Dtest=EmployeeServiceImplTest
mvn test -Dtest=EmployeeControllerTest
mvn test -Dtest=EmployeeMapperTest
mvn test -Dtest=EmployeeEntityTest
mvn test -Dtest=EmployeeRepositoryTest
```

### Run Tests with Coverage (using Maven Surefire)
```bash
mvn test
```

## Maven Commands Reference

| Command | Description |
|---------|-------------|
| `mvn clean` | Remove build directory |
| `mvn compile` | Compile source code |
| `mvn test` | Run all tests |
| `mvn package` | Package into JAR |
| `mvn install` | Install to local repository |
| `mvn clean install` | Clean, compile, test, and package |
| `mvn spring-boot:run` | Run Spring Boot application |
| `mvn dependency:tree` | Show dependency tree |

## Troubleshooting

### Issue: "mvn: command not found"
**Solution**: 
- Verify Maven is installed: `mvn -version`
- Add Maven to PATH environment variable
- Restart terminal/IDE after adding to PATH

### Issue: "Java version mismatch"
**Solution**:
- Check installed Java: `java -version`
- Ensure Java 21 is installed
- Set `JAVA_HOME` environment variable to Java 21 installation path

### Issue: "Port 8080 already in use"
**Solution**: 
- Change port in `application.properties`:
  ```properties
  server.port=8081
  ```
- Or kill process using port 8080

### Issue: "H2 Database connection failed"
**Solution**:
- Verify H2 dependency in pom.xml
- Clear Maven cache: `mvn clean`
- Rebuild: `mvn clean install`

### Issue: "Tests fail"
**Solution**:
- Clear Maven cache: `mvn clean`
- Run individual tests to identify issues
- Check test logs for detailed error messages

## Project Structure Verification

After setup, verify the project structure:

```
Employee/
├── pom.xml
├── README.md
├── SETUP_GUIDE.md
├── .gitignore
├── src/
│   ├── main/
│   │   ├── java/com/employee/
│   │   │   ├── entity/
│   │   │   ├── dto/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   ├── controller/
│   │   │   ├── mapper/
│   │   │   ├── exception/
│   │   │   ├── config/
│   │   │   └── EmployeeApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/com/employee/
│       │   ├── service/
│       │   ├── controller/
│       │   ├── mapper/
│       │   ├── entity/
│       │   └── repository/
│       └── resources/
│           └── application.properties
└── target/
    └── (build output)
```

## Development Workflow

### 1. Create New Feature Branch
```bash
git checkout -b feature/your-feature-name
```

### 2. Make Changes
- Edit source files in `src/main/java`
- Write/update tests in `src/test/java`

### 3. Test Your Changes
```bash
mvn clean test
```

### 4. Build Locally
```bash
mvn clean package
```

### 5. Test the Build
```bash
java -jar target/employee-crud-app-1.0.0.jar
```

## Performance Tips

1. **Use Maven offline mode** (if dependencies are cached):
   ```bash
   mvn -o clean install
   ```

2. **Skip tests during development**:
   ```bash
   mvn clean package -DskipTests
   ```

3. **Use Maven daemon** for faster builds:
   ```bash
   mvnw
   ```

4. **Increase Maven memory**:
   ```bash
   export MAVEN_OPTS="-Xmx1024m -XX:MaxPermSize=512m"
   ```

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA Guide](https://spring.io/projects/spring-data-jpa)
- [Maven Documentation](https://maven.apache.org/)
- [H2 Database](https://www.h2database.com/)
- [Swagger/OpenAPI](https://swagger.io/)
- [JUnit 5 Documentation](https://junit.org/junit5/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)

## Getting Help

If you encounter issues:
1. Check the troubleshooting section above
2. Review application logs
3. Check Maven build output
4. Verify all prerequisites are installed correctly
5. Contact the Technical Lead for assistance

