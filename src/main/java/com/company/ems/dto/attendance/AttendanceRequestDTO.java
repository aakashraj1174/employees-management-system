package com.company.ems.dto.attendance;


import com.company.ems.entity.AttendanceStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AttendanceRequestDTO {

    @NotNull(message = "Employee Id is required")
    private Long employeeId;



    @NotNull(message = "Date is required")
    private LocalDate date;


    @NotNull(message = "Status is required")
    private AttendanceStatus status;


    private LocalTime checkIn;
    private LocalTime checkOut;






}