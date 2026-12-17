package com.company.ems.dto.leave;


import com.company.ems.entity.Employee;
import com.company.ems.entity.LeaveStatus;
import com.company.ems.entity.LeaveType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class LeaveResponseDTO {

    private long id;
    private Long employeeId;
    private String employeeName;
    private String employeeCode;
    private LeaveType leaveType;
    private String reasons;
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveStatus leaveStatus;
    private Long approvedById;
    private String approvedByName;

}



