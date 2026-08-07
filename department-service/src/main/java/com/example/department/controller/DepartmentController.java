package com.example.department.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.department.dto.DepartmentDTO;
import com.example.department.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    // Save Single Department
    @PostMapping
    public DepartmentDTO save(@RequestBody DepartmentDTO departmentDTO) {
        return service.saveDepartment(departmentDTO);
    }

    // Save Multiple Departments
    @PostMapping("/all")
    public List<DepartmentDTO> saveAll(@RequestBody List<DepartmentDTO> departmentDTOs) {
        return service.saveDepartments(departmentDTOs);
    }

    // Get All Departments
    @GetMapping
    public List<DepartmentDTO> getAll() {
        return service.getAllDepartments();
    }

    // Get Department By ID
    @GetMapping("/{id}")
    public DepartmentDTO getOne(@PathVariable Long id) {
        return service.getDepartment(id);
    }
}