package com.company.ems.dto.department;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class DepartmentRequest {

@NotBlank(message = "name is required")
        private String name;

private String location;



}