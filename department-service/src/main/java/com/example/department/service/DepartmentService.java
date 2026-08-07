package com.example.department.service;

import java.util.List;

import com.example.department.dto.DepartmentDTO;

public interface DepartmentService {

    DepartmentDTO saveDepartment(DepartmentDTO departmentDTO);

    List<DepartmentDTO> saveDepartments(List<DepartmentDTO> departmentDTOs);

    List<DepartmentDTO> getAllDepartments();

    DepartmentDTO getDepartment(Long id);

}