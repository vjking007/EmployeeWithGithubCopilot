package com.employee.mapper;

import com.employee.dto.AddressDTO;
import com.employee.dto.EmployeeDTO;
import com.employee.entity.Address;
import com.employee.entity.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Employee Mapper Tests")
class EmployeeMapperTest {

    private EmployeeMapper employeeMapper;
    private Employee employee;
    private EmployeeDTO employeeDTO;
    private Address address;
    private AddressDTO addressDTO;

    @BeforeEach
    void setUp() {
        employeeMapper = new EmployeeMapper();

        addressDTO = AddressDTO.builder()
                .id(1L)
                .city("New York")
                .country("USA")
                .build();

        address = Address.builder()
                .id(1L)
                .city("New York")
                .country("USA")
                .build();

        LocalDateTime now = LocalDateTime.now();

        employeeDTO = EmployeeDTO.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .address(addressDTO)
                .createdAt(now)
                .updatedAt(now)
                .build();

        employee = Employee.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .address(address)
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    @Test
    @DisplayName("Convert Employee Entity to DTO - Success")
    void testToDTO_Success() {
        // Act
        EmployeeDTO result = employeeMapper.toDTO(employee);

        // Assert
        assertNotNull(result);
        assertEquals(employee.getId(), result.getId());
        assertEquals(employee.getName(), result.getName());
        assertEquals(employee.getEmail(), result.getEmail());
        assertEquals(employee.getCreatedAt(), result.getCreatedAt());
        assertEquals(employee.getUpdatedAt(), result.getUpdatedAt());
        assertNotNull(result.getAddress());
        assertEquals(address.getCity(), result.getAddress().getCity());
        assertEquals(address.getCountry(), result.getAddress().getCountry());
    }

    @Test
    @DisplayName("Convert Employee Entity to DTO - Null Entity")
    void testToDTO_NullEntity() {
        // Act
        EmployeeDTO result = employeeMapper.toDTO(null);

        // Assert
        assertNull(result);
    }

    @Test
    @DisplayName("Convert EmployeeDTO to Entity - Success")
    void testToEntity_Success() {
        // Act
        Employee result = employeeMapper.toEntity(employeeDTO);

        // Assert
        assertNotNull(result);
        assertEquals(employeeDTO.getId(), result.getId());
        assertEquals(employeeDTO.getName(), result.getName());
        assertEquals(employeeDTO.getEmail(), result.getEmail());
        assertEquals(employeeDTO.getCreatedAt(), result.getCreatedAt());
        assertEquals(employeeDTO.getUpdatedAt(), result.getUpdatedAt());
        assertNotNull(result.getAddress());
        assertEquals(addressDTO.getCity(), result.getAddress().getCity());
        assertEquals(addressDTO.getCountry(), result.getAddress().getCountry());
    }

    @Test
    @DisplayName("Convert EmployeeDTO to Entity - Null DTO")
    void testToEntity_NullDTO() {
        // Act
        Employee result = employeeMapper.toEntity(null);

        // Assert
        assertNull(result);
    }

    @Test
    @DisplayName("Convert Address Entity to DTO - Success")
    void testAddressToDTO_Success() {
        // Act
        AddressDTO result = employeeMapper.addressToDTO(address);

        // Assert
        assertNotNull(result);
        assertEquals(address.getId(), result.getId());
        assertEquals(address.getCity(), result.getCity());
        assertEquals(address.getCountry(), result.getCountry());
    }

    @Test
    @DisplayName("Convert Address Entity to DTO - Null Entity")
    void testAddressToDTO_NullEntity() {
        // Act
        AddressDTO result = employeeMapper.addressToDTO(null);

        // Assert
        assertNull(result);
    }

    @Test
    @DisplayName("Convert AddressDTO to Entity - Success")
    void testAddressDTOToEntity_Success() {
        // Act
        Address result = employeeMapper.addressDTOToEntity(addressDTO);

        // Assert
        assertNotNull(result);
        assertEquals(addressDTO.getId(), result.getId());
        assertEquals(addressDTO.getCity(), result.getCity());
        assertEquals(addressDTO.getCountry(), result.getCountry());
    }

    @Test
    @DisplayName("Convert AddressDTO to Entity - Null DTO")
    void testAddressDTOToEntity_NullDTO() {
        // Act
        Address result = employeeMapper.addressDTOToEntity(null);

        // Assert
        assertNull(result);
    }

    @Test
    @DisplayName("Convert Employee with Null Address to DTO")
    void testToDTO_NullAddress() {
        // Arrange
        Employee employeeWithoutAddress = Employee.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .address(null)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // Act
        EmployeeDTO result = employeeMapper.toDTO(employeeWithoutAddress);

        // Assert
        assertNotNull(result);
        assertNull(result.getAddress());
    }

    @Test
    @DisplayName("Convert EmployeeDTO with Null Address to Entity")
    void testToEntity_NullAddress() {
        // Arrange
        EmployeeDTO dtoWithoutAddress = EmployeeDTO.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .address(null)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // Act
        Employee result = employeeMapper.toEntity(dtoWithoutAddress);

        // Assert
        assertNotNull(result);
        assertNull(result.getAddress());
    }
}

