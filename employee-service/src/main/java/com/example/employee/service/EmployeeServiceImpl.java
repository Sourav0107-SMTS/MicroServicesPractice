package com.example.employee.service;

import com.example.employee.dto.APIResponseDto;
import com.example.employee.dto.Department;
import org.springframework.web.client.RestTemplate;
import com.example.employee.dto.Department;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;

import java.util.stream.Collectors;

import com.example.employee.dto.EmployeeDTO;
import com.example.employee.exception.ResourceNotFoundException;
import com.example.employee.mapper.EmployeeMapper;
@Service
public class EmployeeServiceImpl implements EmployeeService {
	private final RestTemplate restTemplate;
    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository,
            RestTemplate restTemplate) {
            this.repository = repository;
            this.restTemplate = restTemplate;
            }

    @Override
    public EmployeeDTO saveEmployee(EmployeeDTO dto) {

        return EmployeeMapper.toDTO(
                repository.save(
                        EmployeeMapper.toEntity(dto)));
    }

    @Override
    public List<EmployeeDTO> saveEmployees(List<EmployeeDTO> dtos) {

        return repository.saveAll(
                dtos.stream()
                        .map(EmployeeMapper::toEntity)
                        .collect(Collectors.toList()))
                .stream()
                .map(EmployeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {

        return repository.findAll()
                .stream()
                .map(EmployeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO getEmployee(Long id) {

        return EmployeeMapper.toDTO(
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee not found with id : " + id)));
    }
    
    @Override
    public APIResponseDto getEmployeeWithDepartment(Long id) {

        Employee employee = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with id : " + id));

        Department department = restTemplate.getForObject(
                "http://localhost:8081/departments/" + employee.getDepartmentId(),
                Department.class);

        APIResponseDto response = new APIResponseDto();

        response.setEmployee(employee);
        response.setDepartment(department);

        return response;
    }
}