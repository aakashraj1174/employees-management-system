package com.company.ems.dto.employee;
import jakarta.validation.constraints.*;
import lombok.Data;


@Data
public class EmployeeRequestDTO {



    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank (message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "password id required")
    @Size(min = 8, message = "password must be at least 8 characters")
    private String password;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be positive")
    private Double salary;

    @NotNull(message = "Required department id")
    private Long departmentId;

    @NotNull(message = "Required role id")
    private Long roleId;

}


