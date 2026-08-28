package com.company.ems.dto.employee;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;


@Data
public class EmployeeRequestDTO {



    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank (message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be positive")
    private Double salary;

    @NotNull(message = "Required department id")
    private Long departmentId;

    @NotNull(message = "Required role id")
    private Long roleId;

}


