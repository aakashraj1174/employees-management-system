package com.company.ems.dto.leave;


import com.company.ems.entity.LeaveType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class LeaveRequestDTO {

    @NotNull(message = "Employee id is required")
    private Long employeeId;


    @NotNull(message = "leave type is required")
    private LeaveType leaveType;

    @NotBlank(message = "leave reason is required")
    private String reasons;

    @NotNull(message = "start date is required")
    private LocalDate startDate;
    @NotNull(message = "end date is required")
    private LocalDate endDate;




}