package com.employee.service;

import com.employee.dto.AddressDTO;
import com.employee.dto.EmployeeDTO;
import com.employee.entity.Address;
import com.employee.entity.Employee;
import com.employee.exception.EmployeeAlreadyExistsException;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.mapper.EmployeeMapper;
import com.employee.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Employee Service Tests")
class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    private EmployeeDTO employeeDTO;
    private Employee employee;
    private Address address;
    private AddressDTO addressDTO;

    @BeforeEach
    void setUp() {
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

        employeeDTO = EmployeeDTO.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .address(addressDTO)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        employee = Employee.builder()
                .id(1L)
                .name("John Doe")
                .email("john@example.com")
                .address(address)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    @DisplayName("Create Employee - Success")
    void testCreateEmployee_Success() {
        // Arrange
        when(employeeRepository.findByEmail(employeeDTO.getEmail())).thenReturn(Optional.empty());
        when(employeeMapper.toEntity(employeeDTO)).thenReturn(employee);
        when(employeeRepository.save(employee)).thenReturn(employee);
        when(employeeMapper.toDTO(employee)).thenReturn(employeeDTO);

        // Act
        EmployeeDTO result = employeeService.createEmployee(employeeDTO);

        // Assert
        assertNotNull(result);
        assertEquals(employeeDTO.getName(), result.getName());
        assertEquals(employeeDTO.getEmail(), result.getEmail());
        verify(employeeRepository, times(1)).findByEmail(employeeDTO.getEmail());
        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @Test
    @DisplayName("Create Employee - Email Already Exists")
    void testCreateEmployee_EmailAlreadyExists() {
        // Arrange
        when(employeeRepository.findByEmail(employeeDTO.getEmail())).thenReturn(Optional.of(employee));

        // Act & Assert
        assertThrows(EmployeeAlreadyExistsException.class,
            () -> employeeService.createEmployee(employeeDTO));
        verify(employeeRepository, times(1)).findByEmail(employeeDTO.getEmail());
        verify(employeeRepository, never()).save(any(Employee.class));
    }

    @Test
    @DisplayName("Get Employee By ID - Success")
    void testGetEmployeeById_Success() {
        // Arrange
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(employeeMapper.toDTO(employee)).thenReturn(employeeDTO);

        // Act
        EmployeeDTO result = employeeService.getEmployeeById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(employeeDTO.getId(), result.getId());
        assertEquals(employeeDTO.getName(), result.getName());
        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Get Employee By ID - Not Found")
    void testGetEmployeeById_NotFound() {
        // Arrange
        when(employeeRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EmployeeNotFoundException.class,
            () -> employeeService.getEmployeeById(999L));
        verify(employeeRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Get All Employees - Success")
    void testGetAllEmployees_Success() {
        // Arrange
        Employee employee2 = Employee.builder()
                .id(2L)
                .name("Jane Doe")
                .email("jane@example.com")
                .build();

        List<Employee> employeeList = Arrays.asList(employee, employee2);
        List<EmployeeDTO> employeeDTOList = Arrays.asList(employeeDTO,
            EmployeeDTO.builder()
                .id(2L)
                .name("Jane Doe")
                .email("jane@example.com")
                .build());

        when(employeeRepository.findAll()).thenReturn(employeeList);
        when(employeeMapper.toDTO(employee)).thenReturn(employeeDTO);
        when(employeeMapper.toDTO(employee2)).thenReturn(employeeDTOList.get(1));

        // Act
        List<EmployeeDTO> result = employeeService.getAllEmployees();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(employeeRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Update Employee - Success")
    void testUpdateEmployee_Success() {
        // Arrange
        EmployeeDTO updateDTO = EmployeeDTO.builder()
                .name("John Updated")
                .email("john.updated@example.com")
                .address(addressDTO)
                .build();

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(employeeRepository.findByEmail("john.updated@example.com")).thenReturn(Optional.empty());
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);
        when(employeeMapper.toDTO(employee)).thenReturn(employeeDTO);
        when(employeeMapper.addressDTOToEntity(addressDTO)).thenReturn(address);

        // Act
        EmployeeDTO result = employeeService.updateEmployee(1L, updateDTO);

        // Assert
        assertNotNull(result);
        verify(employeeRepository, times(1)).findById(1L);
        verify(employeeRepository, times(1)).save(any(Employee.class));
    }

    @Test
    @DisplayName("Update Employee - Not Found")
    void testUpdateEmployee_NotFound() {
        // Arrange
        when(employeeRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EmployeeNotFoundException.class,
            () -> employeeService.updateEmployee(999L, employeeDTO));
        verify(employeeRepository, times(1)).findById(999L);
    }

    @Test
    @DisplayName("Update Employee - Email Already Exists")
    void testUpdateEmployee_EmailAlreadyExists() {
        // Arrange
        EmployeeDTO updateDTO = EmployeeDTO.builder()
                .name("John Updated")
                .email("existing@example.com")
                .build();

        Employee existingEmployee = Employee.builder()
                .id(2L)
                .email("existing@example.com")
                .build();

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(employeeRepository.findByEmail("existing@example.com")).thenReturn(Optional.of(existingEmployee));

        // Act & Assert
        assertThrows(EmployeeAlreadyExistsException.class,
            () -> employeeService.updateEmployee(1L, updateDTO));
        verify(employeeRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Delete Employee - Success")
    void testDeleteEmployee_Success() {
        // Arrange
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

        // Act
        employeeService.deleteEmployee(1L);

        // Assert
        verify(employeeRepository, times(1)).findById(1L);
        verify(employeeRepository, times(1)).delete(employee);
    }

    @Test
    @DisplayName("Delete Employee - Not Found")
    void testDeleteEmployee_NotFound() {
        // Arrange
        when(employeeRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EmployeeNotFoundException.class,
            () -> employeeService.deleteEmployee(999L));
        verify(employeeRepository, times(1)).findById(999L);
        verify(employeeRepository, never()).delete(any(Employee.class));
    }

    @Test
    @DisplayName("Get Employee By Email - Success")
    void testGetEmployeeByEmail_Success() {
        // Arrange
        when(employeeRepository.findByEmail("john@example.com")).thenReturn(Optional.of(employee));
        when(employeeMapper.toDTO(employee)).thenReturn(employeeDTO);

        // Act
        EmployeeDTO result = employeeService.getEmployeeByEmail("john@example.com");

        // Assert
        assertNotNull(result);
        assertEquals(employeeDTO.getEmail(), result.getEmail());
        verify(employeeRepository, times(1)).findByEmail("john@example.com");
    }

    @Test
    @DisplayName("Get Employee By Email - Not Found")
    void testGetEmployeeByEmail_NotFound() {
        // Arrange
        when(employeeRepository.findByEmail("nonexistent@example.com")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(EmployeeNotFoundException.class,
            () -> employeeService.getEmployeeByEmail("nonexistent@example.com"));
        verify(employeeRepository, times(1)).findByEmail("nonexistent@example.com");
    }
}

