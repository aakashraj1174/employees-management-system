package com.company.ems.mapper;

import com.company.ems.dto.employee.EmployeeRequestDTO;
import com.company.ems.dto.employee.EmployeeResponseDTO;
import com.company.ems.entity.Department;
import com.company.ems.entity.Employee;
import com.company.ems.entity.Role;
import org.springframework.stereotype.Component;


@Component
public class EmployeeMapper {

    public EmployeeResponseDTO toEmployeeResponseDTO(Employee employee) {
        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setSalary(employee.getSalary());
        dto.setEmployeeCode(employee.getEmployeeCode());
        dto.setDepartmentName(
                employee.getDepartment() != null? employee.getDepartment().getName():null
        );

        dto.setRoleName(employee.getRole() != null? employee.getRole().getName() : null);
        return dto;

    }

    public Employee toEntity(EmployeeRequestDTO dto, Department department, Role role) {
        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(department);
        employee.setRole(role);
        return employee;

    }

    public void updatingEntity(Employee employee, EmployeeRequestDTO dto, Department department, Role role){
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(department);
        employee.setRole(role);

    }

}