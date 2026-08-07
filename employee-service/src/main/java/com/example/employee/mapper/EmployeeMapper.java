package com.example.employee.mapper;

import com.example.employee.dto.EmployeeDTO;
import com.example.employee.entity.Employee;

public class EmployeeMapper {

    // Convert Entity -> DTO
    public static EmployeeDTO toDTO(Employee employee) {

        if (employee == null) {
            return null;
        }

        EmployeeDTO dto = new EmployeeDTO();

        dto.setId(employee.getId());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setEmail(employee.getEmail());
        dto.setDepartmentId(employee.getDepartmentId());

        return dto;
    }

    // Convert DTO -> Entity
    public static Employee toEntity(EmployeeDTO dto) {

        if (dto == null) {
            return null;
        }

        Employee employee = new Employee();

        employee.setId(dto.getId());
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setDepartmentId(dto.getDepartmentId());

        return employee;
    }
}