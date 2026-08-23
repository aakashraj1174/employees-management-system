package com.company.ems.controller;
import com.company.ems.dto.employee.EmployeeRequestDTO;
import com.company.ems.dto.employee.EmployeeResponseDTO;
import com.company.ems.entity.Employee;
import com.company.ems.mapper.EmployeeMapper;
import com.company.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;


    public EmployeeController(EmployeeService employeeService ){
        this.employeeService = employeeService;


    }
    @GetMapping
    public ResponseEntity<List<EmployeeResponseDTO>> getAllEmployee(){
        return ResponseEntity.ok(employeeService.getAllEmployee());
    }
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO>getEmployeeById(@PathVariable Long id){
        return ResponseEntity.ok( employeeService.getEmployeeById(id));

    }

    @PostMapping
    public ResponseEntity<EmployeeResponseDTO> createEmployee(@Valid @RequestBody EmployeeRequestDTO dto ){
        EmployeeResponseDTO response  = employeeService.createEmployee(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);


    }
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeRequestDTO dto){
        EmployeeResponseDTO updatedEmployee = employeeService.updateEmployee(id, dto);
        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

}