package com.company.ems.controller;

import com.company.ems.dto.department.DepartmentRequest;
import com.company.ems.dto.department.DepartmentResponse;
import com.company.ems.entity.Department;
import com.company.ems.service.DepartmentService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/departments")

public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService ){
        this.departmentService = departmentService;

    }
    @GetMapping
    public ResponseEntity<List<DepartmentResponse>> getAllDepartment(){
        return ResponseEntity.ok(departmentService.getAllDepartment());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponse> getDepartmentById(@PathVariable Long id ){
        DepartmentResponse getOneDepartment = departmentService.getDepartmentById(id);
        return ResponseEntity.status(200).body(getOneDepartment);
    }

    @PostMapping("/{id}")
    public ResponseEntity<DepartmentResponse> createDepartment(@RequestBody Department department,
                                                               @Valid @PathVariable DepartmentRequest request){
         DepartmentResponse response = departmentService.createDepartment(request);
         return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PutMapping("/{id}")
    public ResponseEntity<DepartmentResponse> updateDepartment(@PathVariable Long id,
                                                               @Valid @RequestBody DepartmentRequest request){
        return ResponseEntity.ok(departmentService.updateDepartment(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteDepartment(@PathVariable Long id){
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}