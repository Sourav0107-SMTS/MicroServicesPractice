package com.example.employee.service;

import java.util.List;

import com.example.employee.dto.APIResponseDto;
import com.example.employee.dto.EmployeeDTO;

public interface EmployeeService {

    EmployeeDTO saveEmployee(EmployeeDTO employeeDTO);

    List<EmployeeDTO> saveEmployees(List<EmployeeDTO> employeeDTOs);

    List<EmployeeDTO> getAllEmployees();

    EmployeeDTO getEmployee(Long id);

    APIResponseDto getEmployeeWithDepartment(Long id);
}