package com.company.ems.mapper;


import com.company.ems.dto.role.RoleRequest;
import com.company.ems.dto.role.RoleResponse;
import com.company.ems.entity.Role;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {

    public RoleResponse toRoleResponse(Role role) {
        RoleResponse response = new RoleResponse();
        response.setId(role.getId());
        response.setId(role.getId());
        response.setName(role.getName());
        response.setDescription(role.getDescription());

        return response;

    }

    public Role toEntity(RoleRequest dto) {
        Role role = new Role();
        role.setName(dto.getName());
        role.setDescription(dto.getDescription());

        return role;
    }
}