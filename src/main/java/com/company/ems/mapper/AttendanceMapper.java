package com.company.ems.mapper;

import com.company.ems.dto.attendance.AttendanceRequestDTO;
import com.company.ems.dto.attendance.AttendanceResponseDTO;
import com.company.ems.dto.leave.LeaveRequestDTO;
import com.company.ems.entity.Attendance;
import com.company.ems.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class AttendanceMapper {

    public Attendance toEntity(AttendanceRequestDTO dto, Employee employee) {
        Attendance attendance = new Attendance();
        attendance.setEmployee(employee);
        attendance.setDate(dto.getDate());
        attendance.setStatus(dto.getStatus());
        attendance.setCheckIn(dto.getCheckIn());
        attendance.setCheckOut(dto.getCheckOut());
        return attendance;

    }

    public AttendanceResponseDTO toAttendanceResponseDTO(Attendance attendance) {
        AttendanceResponseDTO response = new AttendanceResponseDTO();
        response.setId(attendance.getId());
        response.setEmployeeId(attendance.getEmployee().getId());
        response.setEmployeeName(attendance.getEmployee().getName());
        response.setEmployeeCode(attendance.getEmployee().getEmployeeCode());
        response.setDate(attendance.getDate());
        response.setStatus(attendance.getStatus());
        response.setCheckIn(attendance.getCheckIn());
        response.setCheckOut(attendance.getCheckOut());

        return response;

    }


}
