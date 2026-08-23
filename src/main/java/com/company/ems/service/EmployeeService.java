package com.company.ems.service;

import com.company.ems.dto.employee.EmployeeRequestDTO;
import com.company.ems.dto.employee.EmployeeResponseDTO;
import com.company.ems.entity.Department;
import com.company.ems.entity.Employee;
import com.company.ems.mapper.EmployeeMapper;
import com.company.ems.repository.DepartmentRepository;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.exception.ResourceNotFoundException;
import java.util.List;

import com.company.ems.util.CodeGenerator;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService{

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper employeeMapper;
    private final CodeGenerator codeGenerator;

    public EmployeeService(EmployeeRepository employeeRepository , DepartmentRepository departmentRepository , EmployeeMapper employeeMapper, CodeGenerator codeGenerator){

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        this.employeeMapper = employeeMapper;
        this.codeGenerator = codeGenerator;
    }
    public List<EmployeeResponseDTO>getAllEmployee(){
        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toEmployeeResponseDTO)
                .toList();


    }

    public EmployeeResponseDTO getEmployeeById(Long id){
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found " + id));

        return employeeMapper.toEmployeeResponseDTO(employee);


    }

    public EmployeeResponseDTO updateEmployee(Long id, @Valid EmployeeRequestDTO dto){
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("employee not found" + id));

        Department department = departmentRepository.findById(dto.getDepartmentId())
                        .orElseThrow(()-> new ResourceNotFoundException("department not found"));

        existingEmployee.setEmail(dto.getEmail());
        existingEmployee.setName(dto.getName());
        existingEmployee.setDepartment(department);
        existingEmployee.setSalary(dto.getSalary());

        Employee savedEmployee = employeeRepository.save(existingEmployee);

        return employeeMapper.toEmployeeResponseDTO((savedEmployee));
    }

    public void deleteEmployee(Long id){
        Employee existingEmployee = employeeRepository.findById(id)
                        .orElseThrow(()-> new ResourceNotFoundException("Employee not found " + id));

        employeeRepository.delete(existingEmployee);
    }

    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO requestDto){

        Department department = departmentRepository.findById(requestDto.getDepartmentId())
                .orElseThrow(() ->  new ResourceNotFoundException("Department not found"));

        Employee employee = employeeMapper.toEntity(requestDto , department);
        employee.setEmployeeCode(codeGenerator.generate());
        Employee savedEmployee = employeeRepository.save(employee);

        return employeeMapper.toEmployeeResponseDTO(savedEmployee);


    }
}

