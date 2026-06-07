# Employee CRUD API - Usage Examples

## Base URL
```
http://localhost:8080/api/v1/employees
```

## 1. Create an Employee

### Request
```bash
curl -X POST http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "address": {
      "city": "New York",
      "country": "USA"
    }
  }'
```

### Response (201 Created)
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "address": {
    "id": 1,
    "city": "New York",
    "country": "USA"
  },
  "createdAt": "2026-06-07T10:30:00",
  "updatedAt": "2026-06-07T10:30:00"
}
```

### Using Postman
1. Method: **POST**
2. URL: `http://localhost:8080/api/v1/employees`
3. Headers: `Content-Type: application/json`
4. Body (raw JSON):
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "address": {
    "city": "New York",
    "country": "USA"
  }
}
```

---

## 2. Get Employee by ID

### Request
```bash
curl -X GET http://localhost:8080/api/v1/employees/1 \
  -H "Content-Type: application/json"
```

### Response (200 OK)
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "address": {
    "id": 1,
    "city": "New York",
    "country": "USA"
  },
  "createdAt": "2026-06-07T10:30:00",
  "updatedAt": "2026-06-07T10:30:00"
}
```

### Using Postman
1. Method: **GET**
2. URL: `http://localhost:8080/api/v1/employees/1`

---

## 3. Get All Employees

### Request
```bash
curl -X GET http://localhost:8080/api/v1/employees \
  -H "Content-Type: application/json"
```

### Response (200 OK)
```json
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "address": {
      "id": 1,
      "city": "New York",
      "country": "USA"
    },
    "createdAt": "2026-06-07T10:30:00",
    "updatedAt": "2026-06-07T10:30:00"
  },
  {
    "id": 2,
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "address": {
      "id": 2,
      "city": "Los Angeles",
      "country": "USA"
    },
    "createdAt": "2026-06-07T11:00:00",
    "updatedAt": "2026-06-07T11:00:00"
  }
]
```

### Using Postman
1. Method: **GET**
2. URL: `http://localhost:8080/api/v1/employees`

---

## 4. Update an Employee

### Request
```bash
curl -X PUT http://localhost:8080/api/v1/employees/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Updated",
    "email": "john.updated@example.com",
    "address": {
      "city": "Los Angeles",
      "country": "USA"
    }
  }'
```

### Response (200 OK)
```json
{
  "id": 1,
  "name": "John Updated",
  "email": "john.updated@example.com",
  "address": {
    "id": 1,
    "city": "Los Angeles",
    "country": "USA"
  },
  "createdAt": "2026-06-07T10:30:00",
  "updatedAt": "2026-06-07T11:45:00"
}
```

### Notes
- `createdAt` remains the same (unchanged)
- `updatedAt` is updated to current timestamp
- Email must be unique (cannot duplicate existing emails)

### Using Postman
1. Method: **PUT**
2. URL: `http://localhost:8080/api/v1/employees/1`
3. Headers: `Content-Type: application/json`
4. Body (raw JSON):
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

---

## 5. Delete an Employee

### Request
```bash
curl -X DELETE http://localhost:8080/api/v1/employees/1 \
  -H "Content-Type: application/json"
```

### Response (204 No Content)
- No response body

### Using Postman
1. Method: **DELETE**
2. URL: `http://localhost:8080/api/v1/employees/1`

---

## 6. Get Employee by Email

### Request
```bash
curl -X GET http://localhost:8080/api/v1/employees/email/john.doe@example.com \
  -H "Content-Type: application/json"
```

### Response (200 OK)
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "address": {
    "id": 1,
    "city": "New York",
    "country": "USA"
  },
  "createdAt": "2026-06-07T10:30:00",
  "updatedAt": "2026-06-07T10:30:00"
}
```

### Using Postman
1. Method: **GET**
2. URL: `http://localhost:8080/api/v1/employees/email/john.doe@example.com`

---

## Error Responses

### 404 Not Found
**Scenario**: Requesting non-existent employee

```json
{
  "timestamp": "2026-06-07T10:35:00",
  "status": 404,
  "error": "Not Found",
  "message": "Employee not found with id: 999",
  "path": "/api/v1/employees/999"
}
```

### 409 Conflict
**Scenario**: Creating employee with duplicate email

```json
{
  "timestamp": "2026-06-07T10:36:00",
  "status": 409,
  "error": "Conflict",
  "message": "Employee with email john.doe@example.com already exists",
  "path": "/api/v1/employees"
}
```

### 500 Internal Server Error
**Scenario**: Server-side error

```json
{
  "timestamp": "2026-06-07T10:37:00",
  "status": 500,
  "error": "Internal Server Error",
  "message": "An unexpected error occurred",
  "path": "/api/v1/employees"
}
```

---

## JavaScript/Fetch Examples

### Create Employee
```javascript
fetch('http://localhost:8080/api/v1/employees', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    name: 'John Doe',
    email: 'john.doe@example.com',
    address: {
      city: 'New York',
      country: 'USA'
    }
  })
})
.then(response => response.json())
.then(data => console.log('Success:', data))
.catch((error) => console.error('Error:', error));
```

### Get All Employees
```javascript
fetch('http://localhost:8080/api/v1/employees')
  .then(response => response.json())
  .then(data => console.log('Employees:', data))
  .catch((error) => console.error('Error:', error));
```

### Update Employee
```javascript
fetch('http://localhost:8080/api/v1/employees/1', {
  method: 'PUT',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    name: 'John Updated',
    email: 'john.updated@example.com',
    address: {
      city: 'Los Angeles',
      country: 'USA'
    }
  })
})
.then(response => response.json())
.then(data => console.log('Updated:', data))
.catch((error) => console.error('Error:', error));
```

### Delete Employee
```javascript
fetch('http://localhost:8080/api/v1/employees/1', {
  method: 'DELETE'
})
.then(response => {
  if (response.ok) {
    console.log('Employee deleted successfully');
  }
})
.catch((error) => console.error('Error:', error));
```

---

## Python Examples

### Create Employee
```python
import requests
import json

url = "http://localhost:8080/api/v1/employees"
headers = {"Content-Type": "application/json"}
payload = {
    "name": "John Doe",
    "email": "john.doe@example.com",
    "address": {
        "city": "New York",
        "country": "USA"
    }
}

response = requests.post(url, headers=headers, json=payload)
print(response.json())
```

### Get All Employees
```python
import requests

url = "http://localhost:8080/api/v1/employees"
response = requests.get(url)
print(response.json())
```

### Update Employee
```python
import requests

url = "http://localhost:8080/api/v1/employees/1"
headers = {"Content-Type": "application/json"}
payload = {
    "name": "John Updated",
    "email": "john.updated@example.com",
    "address": {
        "city": "Los Angeles",
        "country": "USA"
    }
}

response = requests.put(url, headers=headers, json=payload)
print(response.json())
```

### Delete Employee
```python
import requests

url = "http://localhost:8080/api/v1/employees/1"
response = requests.delete(url)
print(f"Status Code: {response.status_code}")
```

---

## Using Swagger UI

1. Start the application
2. Navigate to: `http://localhost:8080/swagger-ui.html`
3. All endpoints are documented with:
   - Request/Response schemas
   - Parameter descriptions
   - Example values
   - Try it out feature

## Tips

- Always include `Content-Type: application/json` header for POST/PUT requests
- Email must be unique across all employees
- Address is optional during creation but recommended
- Timestamps are automatically managed by the system
- Use appropriate HTTP methods (GET for retrieval, POST for creation, PUT for updates, DELETE for deletion)

