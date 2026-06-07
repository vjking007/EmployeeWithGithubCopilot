package com.employee.mapper;

import com.employee.dto.AddressDTO;
import com.employee.dto.EmployeeDTO;
import com.employee.entity.Address;
import com.employee.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public EmployeeDTO toDTO(Employee employee) {
        if (employee == null) {
            return null;
        }

        return EmployeeDTO.builder()
                .id(employee.getId())
                .name(employee.getName())
                .email(employee.getEmail())
                .address(addressToDTO(employee.getAddress()))
                .createdAt(employee.getCreatedAt())
                .updatedAt(employee.getUpdatedAt())
                .build();
    }

    public Employee toEntity(EmployeeDTO employeeDTO) {
        if (employeeDTO == null) {
            return null;
        }

        return Employee.builder()
                .id(employeeDTO.getId())
                .name(employeeDTO.getName())
                .email(employeeDTO.getEmail())
                .address(addressDTOToEntity(employeeDTO.getAddress()))
                .createdAt(employeeDTO.getCreatedAt())
                .updatedAt(employeeDTO.getUpdatedAt())
                .build();
    }

    public AddressDTO addressToDTO(Address address) {
        if (address == null) {
            return null;
        }

        return AddressDTO.builder()
                .id(address.getId())
                .city(address.getCity())
                .country(address.getCountry())
                .build();
    }

    public Address addressDTOToEntity(AddressDTO addressDTO) {
        if (addressDTO == null) {
            return null;
        }

        return Address.builder()
                .id(addressDTO.getId())
                .city(addressDTO.getCity())
                .country(addressDTO.getCountry())
                .build();
    }
}

