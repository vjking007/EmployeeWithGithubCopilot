package com.employee.controller;

import com.employee.dto.AddressDTO;
import com.employee.dto.EmployeeDTO;
import com.employee.exception.EmployeeNotFoundException;
import com.employee.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
@DisplayName("Employee Controller Tests")
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    private EmployeeDTO employeeDTO;
    private AddressDTO addressDTO;

    @BeforeEach
    void setUp() {
        addressDTO = AddressDTO.builder()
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
    }

    @Test
    @DisplayName("Create Employee - Success")
    void testCreateEmployee_Success() throws Exception {
        // Arrange
        when(employeeService.createEmployee(any(EmployeeDTO.class))).thenReturn(employeeDTO);

        // Act & Assert
        mockMvc.perform(post("/api/v1/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employeeDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(employeeDTO.getId()))
                .andExpect(jsonPath("$.name").value(employeeDTO.getName()))
                .andExpect(jsonPath("$.email").value(employeeDTO.getEmail()));

        verify(employeeService, times(1)).createEmployee(any(EmployeeDTO.class));
    }

    @Test
    @DisplayName("Get Employee By ID - Success")
    void testGetEmployeeById_Success() throws Exception {
        // Arrange
        when(employeeService.getEmployeeById(1L)).thenReturn(employeeDTO);

        // Act & Assert
        mockMvc.perform(get("/api/v1/employees/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(employeeDTO.getId()))
                .andExpect(jsonPath("$.name").value(employeeDTO.getName()))
                .andExpect(jsonPath("$.email").value(employeeDTO.getEmail()));

        verify(employeeService, times(1)).getEmployeeById(1L);
    }

    @Test
    @DisplayName("Get Employee By ID - Not Found")
    void testGetEmployeeById_NotFound() throws Exception {
        // Arrange
        when(employeeService.getEmployeeById(999L))
                .thenThrow(new EmployeeNotFoundException("Employee not found with id: 999"));

        // Act & Assert
        mockMvc.perform(get("/api/v1/employees/999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(employeeService, times(1)).getEmployeeById(999L);
    }

    @Test
    @DisplayName("Get All Employees - Success")
    void testGetAllEmployees_Success() throws Exception {
        // Arrange
        EmployeeDTO employee2 = EmployeeDTO.builder()
                .id(2L)
                .name("Jane Doe")
                .email("jane@example.com")
                .build();

        List<EmployeeDTO> employees = Arrays.asList(employeeDTO, employee2);
        when(employeeService.getAllEmployees()).thenReturn(employees);

        // Act & Assert
        mockMvc.perform(get("/api/v1/employees")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].id").value(employeeDTO.getId()))
                .andExpect(jsonPath("$[1].id").value(employee2.getId()));

        verify(employeeService, times(1)).getAllEmployees();
    }

    @Test
    @DisplayName("Update Employee - Success")
    void testUpdateEmployee_Success() throws Exception {
        // Arrange
        EmployeeDTO updateDTO = EmployeeDTO.builder()
                .name("John Updated")
                .email("john.updated@example.com")
                .address(addressDTO)
                .build();

        EmployeeDTO updatedEmployee = EmployeeDTO.builder()
                .id(1L)
                .name("John Updated")
                .email("john.updated@example.com")
                .address(addressDTO)
                .createdAt(employeeDTO.getCreatedAt())
                .updatedAt(LocalDateTime.now())
                .build();

        when(employeeService.updateEmployee(eq(1L), any(EmployeeDTO.class))).thenReturn(updatedEmployee);

        // Act & Assert
        mockMvc.perform(put("/api/v1/employees/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("John Updated"));

        verify(employeeService, times(1)).updateEmployee(eq(1L), any(EmployeeDTO.class));
    }

    @Test
    @DisplayName("Update Employee - Not Found")
    void testUpdateEmployee_NotFound() throws Exception {
        // Arrange
        when(employeeService.updateEmployee(eq(999L), any(EmployeeDTO.class)))
                .thenThrow(new EmployeeNotFoundException("Employee not found with id: 999"));

        // Act & Assert
        mockMvc.perform(put("/api/v1/employees/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employeeDTO)))
                .andExpect(status().isNotFound());

        verify(employeeService, times(1)).updateEmployee(eq(999L), any(EmployeeDTO.class));
    }

    @Test
    @DisplayName("Delete Employee - Success")
    void testDeleteEmployee_Success() throws Exception {
        // Arrange
        doNothing().when(employeeService).deleteEmployee(1L);

        // Act & Assert
        mockMvc.perform(delete("/api/v1/employees/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());

        verify(employeeService, times(1)).deleteEmployee(1L);
    }

    @Test
    @DisplayName("Delete Employee - Not Found")
    void testDeleteEmployee_NotFound() throws Exception {
        // Arrange
        doThrow(new EmployeeNotFoundException("Employee not found with id: 999"))
                .when(employeeService).deleteEmployee(999L);

        // Act & Assert
        mockMvc.perform(delete("/api/v1/employees/999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(employeeService, times(1)).deleteEmployee(999L);
    }

    @Test
    @DisplayName("Get Employee By Email - Success")
    void testGetEmployeeByEmail_Success() throws Exception {
        // Arrange
        when(employeeService.getEmployeeByEmail("john@example.com")).thenReturn(employeeDTO);

        // Act & Assert
        mockMvc.perform(get("/api/v1/employees/email/john@example.com")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("john@example.com"))
                .andExpect(jsonPath("$.name").value("John Doe"));

        verify(employeeService, times(1)).getEmployeeByEmail("john@example.com");
    }

    @Test
    @DisplayName("Get Employee By Email - Not Found")
    void testGetEmployeeByEmail_NotFound() throws Exception {
        // Arrange
        when(employeeService.getEmployeeByEmail("nonexistent@example.com"))
                .thenThrow(new EmployeeNotFoundException("Employee not found with email: nonexistent@example.com"));

        // Act & Assert
        mockMvc.perform(get("/api/v1/employees/email/nonexistent@example.com")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(employeeService, times(1)).getEmployeeByEmail("nonexistent@example.com");
    }
}

