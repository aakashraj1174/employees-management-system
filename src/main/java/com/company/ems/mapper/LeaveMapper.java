package com.company.ems.mapper;

import com.company.ems.dto.leave.LeaveRequestDTO;
import com.company.ems.dto.leave.LeaveResponseDTO;
import com.company.ems.entity.Employee;
import com.company.ems.entity.Leave;
import com.company.ems.entity.LeaveStatus;
import jakarta.validation.constraints.Null;
import org.springframework.stereotype.Component;

@Component
public class LeaveMapper {


    public Leave toEntity (Employee employee, LeaveRequestDTO dto){

        Leave leave = new Leave();
        leave.setEmployee(employee);
        leave.setLeaveType(dto.getLeaveType());
        leave.setReasons(dto.getReasons());
        leave.setStartDate(dto.getStartDate());
        leave.setEndDate(dto.getEndDate());
        leave.setLeaveStatus(LeaveStatus.PENDING);

        return leave;


    }

    public LeaveResponseDTO toLeaveResponseDTO (Leave leave) {
        LeaveResponseDTO responseDto = new LeaveResponseDTO();
        responseDto.setId(leave.getId());
        responseDto.setEmployeeId(leave.getEmployee().getId());
        responseDto.setEmployeeName(leave.getEmployee().getName());
        responseDto.setEmployeeCode(leave.getEmployee().getEmployeeCode());
        responseDto.setLeaveType(leave.getLeaveType());
        responseDto.setReasons(leave.getReasons());
        responseDto.setStartDate(leave.getStartDate());
        responseDto.setEndDate(leave.getEndDate());
        responseDto.setLeaveStatus(leave.getLeaveStatus());

        if (leave.getApprovedBy() != null) {
            responseDto.setApprovedById(leave.getApprovedBy().getId());
            responseDto.setApprovedByName(leave.getApprovedBy().getName());

        }
        return responseDto;


    }
}
