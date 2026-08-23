package com.company.ems.service;

import com.company.ems.dto.department.DepartmentRequest;
import com.company.ems.dto.department.DepartmentResponse;
import com.company.ems.entity.Department;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.mapper.DepartmentMapper;
import com.company.ems.repository.DepartmentRepository;


import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;


    public DepartmentService(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;


    }


    public DepartmentResponse createDepartment(DepartmentRequest dto) {
        Department department = departmentMapper.toEntity(dto);
        Department saveDepartment = departmentRepository.save(department);
        return departmentMapper.toResponse(saveDepartment);

    }

    public List<DepartmentResponse>getAllDepartment(){
        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toResponse)
                .toList();
    }


    public DepartmentResponse getDepartmentById(Long id){
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found" + id));

        return departmentMapper.toResponse(department);

    }
    public DepartmentResponse updateDepartment(Long id, DepartmentRequest request){
        Department existingDepartment = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found" + id));


        departmentMapper.updateEntity(existingDepartment, request);
        Department updated = departmentRepository.save(existingDepartment);


        return departmentMapper.toResponse(existingDepartment);

    }

    public void deleteDepartment(Long id) {
        Department existingDepartment = departmentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Department is deleted" + id));
        departmentRepository.delete(existingDepartment);


    }

}