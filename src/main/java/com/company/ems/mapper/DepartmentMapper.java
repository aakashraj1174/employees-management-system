package com.company.ems.mapper;

import com.company.ems.dto.department.DepartmentRequest;
import com.company.ems.entity.Department;
import com.company.ems.dto.department.DepartmentResponse;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {


    public DepartmentResponse toResponse(Department department){
        DepartmentResponse response = new DepartmentResponse();
        response.setId(department.getId());
        response.setDepartmentName(department.getName());
        response.setLocation(department.getLocation());
        return response;

    }

    public Department toEntity(DepartmentRequest request) {
        Department department = new Department();
        department.setName(request.getName());
        department.setLocation(request.getLocation());

        return department;

    }
    public void updateEntity(Department department,DepartmentRequest request) {
        department.setName(request.getName());
        department.setLocation(request.getLocation());
    }
}

