package com.employee.repository;

import com.employee.entity.Address;
import com.employee.entity.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@DisplayName("Employee Repository Tests")
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AddressRepository addressRepository;

    private Employee employee;
    private Address address;

    @BeforeEach
    void setUp() {
        address = Address.builder()
                .city("New York")
                .country("USA")
                .build();

        employee = Employee.builder()
                .name("John Doe")
                .email("john@example.com")
                .address(address)
                .build();
    }

    @Test
    @DisplayName("Save Employee - Success")
    void testSaveEmployee_Success() {
        // Act
        Employee savedEmployee = employeeRepository.save(employee);

        // Assert
        assertNotNull(savedEmployee);
        assertNotNull(savedEmployee.getId());
        assertEquals("John Doe", savedEmployee.getName());
        assertEquals("john@example.com", savedEmployee.getEmail());
    }

    @Test
    @DisplayName("Find Employee By ID - Success")
    void testFindById_Success() {
        // Arrange
        Employee savedEmployee = employeeRepository.save(employee);

        // Act
        Optional<Employee> foundEmployee = employeeRepository.findById(savedEmployee.getId());

        // Assert
        assertTrue(foundEmployee.isPresent());
        assertEquals(savedEmployee.getId(), foundEmployee.get().getId());
        assertEquals("John Doe", foundEmployee.get().getName());
    }

    @Test
    @DisplayName("Find Employee By ID - Not Found")
    void testFindById_NotFound() {
        // Act
        Optional<Employee> foundEmployee = employeeRepository.findById(999L);

        // Assert
        assertTrue(foundEmployee.isEmpty());
    }

    @Test
    @DisplayName("Find All Employees - Success")
    void testFindAll_Success() {
        // Arrange
        Employee employee2 = Employee.builder()
                .name("Jane Doe")
                .email("jane@example.com")
                .build();

        employeeRepository.save(employee);
        employeeRepository.save(employee2);

        // Act
        List<Employee> employees = employeeRepository.findAll();

        // Assert
        assertNotNull(employees);
        assertTrue(employees.size() >= 2);
    }

    @Test
    @DisplayName("Find Employee By Email - Success")
    void testFindByEmail_Success() {
        // Arrange
        employeeRepository.save(employee);

        // Act
        Optional<Employee> foundEmployee = employeeRepository.findByEmail("john@example.com");

        // Assert
        assertTrue(foundEmployee.isPresent());
        assertEquals("John Doe", foundEmployee.get().getName());
        assertEquals("john@example.com", foundEmployee.get().getEmail());
    }

    @Test
    @DisplayName("Find Employee By Email - Not Found")
    void testFindByEmail_NotFound() {
        // Act
        Optional<Employee> foundEmployee = employeeRepository.findByEmail("nonexistent@example.com");

        // Assert
        assertTrue(foundEmployee.isEmpty());
    }

    @Test
    @DisplayName("Update Employee - Success")
    void testUpdateEmployee_Success() {
        // Arrange
        Employee savedEmployee = employeeRepository.save(employee);

        // Act
        savedEmployee.setName("John Updated");
        savedEmployee.setEmail("john.updated@example.com");
        Employee updatedEmployee = employeeRepository.save(savedEmployee);

        // Assert
        assertEquals("John Updated", updatedEmployee.getName());
        assertEquals("john.updated@example.com", updatedEmployee.getEmail());
    }

    @Test
    @DisplayName("Delete Employee - Success")
    void testDeleteEmployee_Success() {
        // Arrange
        Employee savedEmployee = employeeRepository.save(employee);

        // Act
        employeeRepository.delete(savedEmployee);

        // Assert
        Optional<Employee> deletedEmployee = employeeRepository.findById(savedEmployee.getId());
        assertTrue(deletedEmployee.isEmpty());
    }

    @Test
    @DisplayName("Employee With Address - Success")
    void testEmployeeWithAddress_Success() {
        // Act
        Employee savedEmployee = employeeRepository.save(employee);

        // Assert
        assertNotNull(savedEmployee.getAddress());
        assertEquals("New York", savedEmployee.getAddress().getCity());
        assertEquals("USA", savedEmployee.getAddress().getCountry());
    }

    @Test
    @DisplayName("CreatedAt and UpdatedAt Timestamps")
    void testTimestamps_Success() {
        // Act
        Employee savedEmployee = employeeRepository.save(employee);

        // Assert
        assertNotNull(savedEmployee.getCreatedAt());
        assertNotNull(savedEmployee.getUpdatedAt());
        assertTrue(savedEmployee.getCreatedAt().isBefore(LocalDateTime.now().plusSeconds(1)));
    }

    @Test
    @DisplayName("Email Unique Constraint - Success")
    void testEmailUniqueConstraint_Success() {
        // Arrange
        Employee employee1 = Employee.builder()
                .name("John Doe")
                .email("john@example.com")
                .build();

        Employee employee2 = Employee.builder()
                .name("Jane Doe")
                .email("john@example.com")
                .build();

        employeeRepository.save(employee1);

        // Act & Assert
        assertThrows(Exception.class, () -> {
            employeeRepository.save(employee2);
            employeeRepository.flush();
        });
    }
}

