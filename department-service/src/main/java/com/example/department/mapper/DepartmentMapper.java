package com.example.department.mapper;

import com.example.department.dto.DepartmentDTO;
import com.example.department.entity.Department;

public class DepartmentMapper {

    // Convert Entity -> DTO
    public static DepartmentDTO toDTO(Department department) {

        if (department == null) {
            return null;
        }

        DepartmentDTO dto = new DepartmentDTO();

        dto.setId(department.getId());
        dto.setDepartmentName(department.getDepartmentName());
        dto.setDepartmentAddress(department.getDepartmentAddress());
        dto.setDepartmentCode(department.getDepartmentCode());

        return dto;
    }

    // Convert DTO -> Entity
    public static Department toEntity(DepartmentDTO dto) {

        if (dto == null) {
            return null;
        }

        Department department = new Department();

        department.setId(dto.getId());
        department.setDepartmentName(dto.getDepartmentName());
        department.setDepartmentAddress(dto.getDepartmentAddress());
        department.setDepartmentCode(dto.getDepartmentCode());

        return department;
    }
}