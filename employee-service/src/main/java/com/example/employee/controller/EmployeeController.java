package com.example.employee.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.dto.APIResponseDto;
import com.example.employee.dto.EmployeeDTO;
import com.example.employee.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // Save Single Employee
    @PostMapping
    public EmployeeDTO save(@RequestBody EmployeeDTO employeeDTO) {
        return service.saveEmployee(employeeDTO);
    }

    // Save Multiple Employees
    @PostMapping("/all")
    public List<EmployeeDTO> saveAll(@RequestBody List<EmployeeDTO> employeeDTOs) {
        return service.saveEmployees(employeeDTOs);
    }

    // Get All Employees
    @GetMapping
    public List<EmployeeDTO> getAll() {
        return service.getAllEmployees();
    }

    // Get Employee By ID
    @GetMapping("/{id}")
    public EmployeeDTO getOne(@PathVariable Long id) {
        return service.getEmployee(id);
    }

    // Get Employee With Department Details
    @GetMapping("/with-department/{id}")
    public APIResponseDto getEmployeeWithDepartment(@PathVariable Long id) {
        return service.getEmployeeWithDepartment(id);
    }
}