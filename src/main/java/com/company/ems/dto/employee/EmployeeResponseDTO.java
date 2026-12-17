
package com.company.ems.dto.employee;

import lombok.Data;


@Data
public class EmployeeResponseDTO {
    private Long id;
    private String name;
    private String email;
    private Double salary;
    private String departmentName;
    private String employeeCode;
    private String roleName;
}
