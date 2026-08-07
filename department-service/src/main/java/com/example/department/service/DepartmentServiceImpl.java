package com.example.department.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.department.entity.Department;
import com.example.department.repository.DepartmentRepository;

import com.example.department.exception.ResourceNotFoundException;

import java.util.stream.Collectors;

import com.example.department.dto.DepartmentDTO;
import com.example.department.mapper.DepartmentMapper;
@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository repository;

    public DepartmentServiceImpl(DepartmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public DepartmentDTO saveDepartment(DepartmentDTO dto) {

        return DepartmentMapper.toDTO(
                repository.save(
                        DepartmentMapper.toEntity(dto)));

    }

    @Override
    public List<DepartmentDTO> saveDepartments(List<DepartmentDTO> dtos) {

        return repository.saveAll(
                dtos.stream()
                    .map(DepartmentMapper::toEntity)
                    .collect(Collectors.toList()))
                .stream()
                .map(DepartmentMapper::toDTO)
                .collect(Collectors.toList());

    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {

        return repository.findAll()
                .stream()
                .map(DepartmentMapper::toDTO)
                .collect(Collectors.toList());

    }

    @Override
    public DepartmentDTO getDepartment(Long id) {

        return DepartmentMapper.toDTO(

                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Department not found with id : " + id))

        );
    }
}