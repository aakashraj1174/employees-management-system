package com.company.ems.dto.department;

import lombok.Data;
@Data
public class DepartmentResponse {
    private long id;
    private String departmentName;
    private String location;
    private int employeeCount;
}