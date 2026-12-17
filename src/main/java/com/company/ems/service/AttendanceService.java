package com.company.ems.service;

import com.company.ems.dto.attendance.AttendanceRequestDTO;
import com.company.ems.dto.attendance.AttendanceResponseDTO;
import com.company.ems.entity.Attendance;
import com.company.ems.entity.Employee;
import com.company.ems.exception.ResourceNotFoundException;
import com.company.ems.mapper.AttendanceMapper;
import com.company.ems.repository.AttendanceRepository;
import com.company.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceMapper attendanceMapper;

    public AttendanceService(AttendanceRepository attendanceRepository, EmployeeRepository employeeRepository, AttendanceMapper attendanceMapper){
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
        this. attendanceMapper = attendanceMapper;

    }

    public List<AttendanceResponseDTO> getAllAttendance() {
        return attendanceRepository.findAll()
                .stream()
                .map(attendanceMapper :: toAttendanceResponseDTO)
                .toList();
    }

    public AttendanceResponseDTO getAttendanceById(Long attendanceId) {
        Attendance attendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(()-> new ResourceNotFoundException("attendance id not found"));
        return attendanceMapper.toAttendanceResponseDTO(attendance);
    }

    public AttendanceResponseDTO createAttendance(AttendanceRequestDTO dto){
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found"));
        Attendance attendance = attendanceMapper.toEntity(dto, employee);
        attendanceRepository.save(attendance);
        return attendanceMapper.toAttendanceResponseDTO(attendance);

    }

    public AttendanceResponseDTO updateAttendance(Long attendanceId, AttendanceRequestDTO dto){
        Attendance existingAttendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(()-> new ResourceNotFoundException("attendance id not found"));

        existingAttendance.setDate(dto.getDate());
        existingAttendance.setStatus(dto.getStatus());
        existingAttendance.setCheckIn(dto.getCheckIn());
        existingAttendance.setCheckOut(dto.getCheckOut());

        Attendance saveAttendance = attendanceRepository.save(existingAttendance);
        return attendanceMapper.toAttendanceResponseDTO(saveAttendance);


    }

    public void deleteAttendance(Long attendanceId){
        Attendance existingAttendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(()-> new ResourceNotFoundException("attendance id not found"));
        attendanceRepository.delete(existingAttendance);
    }
}
