package com.company.ems.controller;


import com.company.ems.dto.role.RoleRequest;
import com.company.ems.dto.role.RoleResponse;
import com.company.ems.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/role")
public class RoleController {

    private final RoleService roleService;
    public RoleController(RoleService roleService) {

        this.roleService = roleService;
    }
    @GetMapping
    public ResponseEntity<List<RoleResponse>> getAllRole(){
        return ResponseEntity.ok(roleService.getAllRoles());

    }
    @GetMapping("/{id}")
    public ResponseEntity<RoleResponse> getRoleById(@PathVariable Long id){
        RoleResponse response = roleService.getRoleById(id);
        return ResponseEntity.status(200).body(response);
    }

    @PostMapping
    public ResponseEntity<RoleResponse> createRole(@RequestBody RoleRequest roleRequest){
        RoleResponse create =roleService.createRole(roleRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(create);

    }

    @PutMapping("/{id}")
    public ResponseEntity<RoleResponse> updateRole(@PathVariable Long id,
                                                   @Valid @RequestBody RoleRequest roleRequest){
        return ResponseEntity.ok(roleService.updateRole(id, roleRequest));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoleById(@PathVariable Long id){
        roleService.deleteRoleById(id);
        return ResponseEntity.noContent().build();

    }
}
