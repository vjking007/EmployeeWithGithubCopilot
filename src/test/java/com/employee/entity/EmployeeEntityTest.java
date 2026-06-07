package com.employee.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Employee Entity Tests")
class EmployeeTest {

    private Employee employee;
    private Address address;

    @BeforeEach
    void setUp() {
        address = Address.builder()
                .id(1L)
                .city("New York")
                .country("USA")
                .build();

        employee = Employee.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .address(address)
                .build();
    }

    @Test
    @DisplayName("Create Employee - Success")
    void testCreateEmployee_Success() {
        // Assert
        assertNotNull(employee);
        assertEquals(1L, employee.getId());
        assertEquals("John Doe", employee.getName());
        assertEquals("john@example.com", employee.getEmail());
        assertNotNull(employee.getAddress());
    }

    @Test
    @DisplayName("Employee onCreate - Sets CreatedAt and UpdatedAt")
    void testEmployeeOnCreate_Success() {
        // Arrange
        LocalDateTime before = LocalDateTime.now().minusSeconds(1);

        // Act
        employee.onCreate();
        LocalDateTime after = LocalDateTime.now().plusSeconds(1);

        // Assert
        assertNotNull(employee.getCreatedAt());
        assertNotNull(employee.getUpdatedAt());
        assertTrue(employee.getCreatedAt().isAfter(before));
        assertTrue(employee.getCreatedAt().isBefore(after));
        assertEquals(employee.getCreatedAt(), employee.getUpdatedAt());
    }

    @Test
    @DisplayName("Employee onUpdate - Updates UpdatedAt")
    void testEmployeeOnUpdate_Success() {
        // Arrange
        employee.onCreate();
        LocalDateTime originalCreatedAt = employee.getCreatedAt();

        try {
            Thread.sleep(100); // Small delay to ensure time difference
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Act
        employee.onUpdate();

        // Assert
        assertEquals(originalCreatedAt, employee.getCreatedAt());
        assertNotEquals(originalCreatedAt, employee.getUpdatedAt());
        assertTrue(employee.getUpdatedAt().isAfter(originalCreatedAt));
    }

    @Test
    @DisplayName("Set Employee Name")
    void testSetEmployeeName() {
        // Act
        employee.setName("Jane Doe");

        // Assert
        assertEquals("Jane Doe", employee.getName());
    }

    @Test
    @DisplayName("Set Employee Email")
    void testSetEmployeeEmail() {
        // Act
        employee.setEmail("jane@example.com");

        // Assert
        assertEquals("jane@example.com", employee.getEmail());
    }

    @Test
    @DisplayName("Set Employee Address")
    void testSetEmployeeAddress() {
        // Arrange
        Address newAddress = Address.builder()
                .id(2L)
                .city("Los Angeles")
                .country("USA")
                .build();

        // Act
        employee.setAddress(newAddress);

        // Assert
        assertEquals(newAddress, employee.getAddress());
        assertEquals("Los Angeles", employee.getAddress().getCity());
    }
}

@DisplayName("Address Entity Tests")
class AddressTest {

    private Address address;

    @BeforeEach
    void setUp() {
        address = Address.builder()
                .id(1L)
                .city("New York")
                .country("USA")
                .build();
    }

    @Test
    @DisplayName("Create Address - Success")
    void testCreateAddress_Success() {
        // Assert
        assertNotNull(address);
        assertEquals(1L, address.getId());
        assertEquals("New York", address.getCity());
        assertEquals("USA", address.getCountry());
    }

    @Test
    @DisplayName("Set Address City")
    void testSetAddressCity() {
        // Act
        address.setCity("Los Angeles");

        // Assert
        assertEquals("Los Angeles", address.getCity());
    }

    @Test
    @DisplayName("Set Address Country")
    void testSetAddressCountry() {
        // Act
        address.setCountry("Canada");

        // Assert
        assertEquals("Canada", address.getCountry());
    }

    @Test
    @DisplayName("Address Equality")
    void testAddressEquality() {
        // Arrange
        Address address2 = Address.builder()
                .id(1L)
                .city("New York")
                .country("USA")
                .build();

        // Assert
        assertEquals(address, address2);
    }
}

