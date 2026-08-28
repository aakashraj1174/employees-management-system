package com.company.ems.service;


import com.company.ems.dto.role.RoleRequest;
import com.company.ems.dto.role.RoleResponse;
import com.company.ems.entity.Role;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.mapper.RoleMapper;
import com.company.ems.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class RoleService {


    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;


    public RoleService(RoleRepository roleRepository, RoleMapper roleMapper){
        this.roleRepository = roleRepository;
        this.roleMapper = roleMapper;
    }

    public List<RoleResponse>getAllRoles(){
                return roleRepository.findAll()
                .stream()
                .map(roleMapper :: toRoleResponse)
                .toList();

    }

    public RoleResponse getRoleById(Long id) {
        Role roles = roleRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Role is not found" + id));
        return roleMapper.toRoleResponse(roles);
    }

    public RoleResponse createRole(RoleRequest dto) {
        Role role = roleMapper.toEntity(dto);
        Role saveRole = roleRepository.save(role);
        return roleMapper.toRoleResponse(saveRole);
    }
    public RoleResponse updateRole(Long id, RoleRequest dto) {
         Role existingRole  = roleRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("role is not found by id" + id));
         existingRole.setName(dto.getName());
         existingRole.setDescription(dto.getDescription());

         Role saveRole = roleRepository.save(existingRole);
         return roleMapper.toRoleResponse(saveRole);

    }
    public void deleteRoleById(Long id) {
        Role existingRole = roleRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("role is not found by id" + id));
        roleRepository.delete(existingRole);
    }
}