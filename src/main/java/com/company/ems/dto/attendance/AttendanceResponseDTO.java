package com.company.ems.dto.attendance;


import com.company.ems.entity.AttendanceStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AttendanceResponseDTO {

    private Long id;
    private Long EmployeeId;
    private String employeeName;
    private String employeeCode;
    private LocalDate date;
    private AttendanceStatus status;
    private LocalTime checkIn;
    private LocalTime checkOut;

}