package com.company.ems.service;


import com.company.ems.dto.leave.LeaveRequestDTO;
import com.company.ems.dto.leave.LeaveResponseDTO;
import com.company.ems.entity.Employee;
import com.company.ems.entity.Leave;
import com.company.ems.entity.LeaveStatus;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.mapper.LeaveMapper;
import com.company.ems.repository.EmployeeRepository;
import com.company.ems.repository.LeaveRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ResourceBundle;


@Service
public class LeaveService {

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveMapper leaveMapper;

    public LeaveService(LeaveRepository leaveRepository,EmployeeRepository employeeRepository, LeaveMapper leaveMapper) {
        this.leaveRepository = leaveRepository;
        this.employeeRepository = employeeRepository;
        this.leaveMapper = leaveMapper;

    }
    public List<LeaveResponseDTO> getAllLeave() {
        return leaveRepository.findAll()
                .stream()
                .map(leaveMapper :: toLeaveResponseDTO)
                .toList();
    }
    public LeaveResponseDTO getLeaveById(Long id)  {
        Leave leave = leaveRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Leave not found"));
        return leaveMapper.toLeaveResponseDTO(leave);

    }
    public List<LeaveResponseDTO> getLeaveByEmployeeId(Long employeeId) {
        return leaveRepository.findByEmployeeId(employeeId)
                .stream()
                .map(leaveMapper :: toLeaveResponseDTO)
                .toList();

    }

    public LeaveResponseDTO applyLeave(LeaveRequestDTO dto) {
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(()-> new ResourceNotFoundException(" Employee not found"));

    if (dto.getEndDate().isBefore(dto.getStartDate())){
        throw new IllegalArgumentException("End date is before start date");
        }
    Leave leave = leaveMapper.toEntity(employee, dto);

    leaveRepository.save(leave);
    return leaveMapper.toLeaveResponseDTO(leave);

    }



    public LeaveResponseDTO approveLeave(Long leaveId, Long approverId) {
        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(()-> new ResourceNotFoundException("Leave not found"));

        Employee approver = employeeRepository.findById(approverId)
                .orElseThrow(()-> new ResourceNotFoundException("approver id not found"));

        leave.setLeaveStatus(LeaveStatus.APPROVED);
        leave.setApprovedBy(approver);

        return leaveMapper.toLeaveResponseDTO(leaveRepository.save(leave));

    }

    public LeaveResponseDTO rejectLeave(Long leaveId, Long approverId) {
        Leave leave = leaveRepository.findById(leaveId)
                .orElseThrow(()-> new ResourceNotFoundException("leave not found"));

        Employee approver = employeeRepository.findById(approverId)
                .orElseThrow(()-> new ResourceNotFoundException("approver id not found"));

        leave.setLeaveStatus(LeaveStatus.REJECTED);
        leave.setApprovedBy(approver);

        return leaveMapper.toLeaveResponseDTO(leaveRepository.save(leave));
    }

    public Void deleteLeave(Long leaveId) {
        Leave existingLeave = leaveRepository.findById(leaveId)
                .orElseThrow(()-> new ResourceNotFoundException("leave not found"));
        leaveRepository.delete(existingLeave);
            return null;
    }


}
