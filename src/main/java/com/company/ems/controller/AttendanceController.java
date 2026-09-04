package com.company.ems.controller;

import com.company.ems.dto.attendance.AttendanceRequestDTO;
import com.company.ems.dto.attendance.AttendanceResponseDTO;
import com.company.ems.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private  final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService){
        this.attendanceService = attendanceService;
    }
    @GetMapping
    public ResponseEntity<List<AttendanceResponseDTO>> getAllAttendance(){
        return ResponseEntity.ok(attendanceService.getAllAttendance());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceResponseDTO> getAttendanceById(@PathVariable Long id){
        AttendanceResponseDTO getOneAttendance = attendanceService.getAttendanceById(id);

        return ResponseEntity.status(200).body(getOneAttendance);
    }

    @PostMapping
    public ResponseEntity<AttendanceResponseDTO>createAttendance(@Valid @RequestBody AttendanceRequestDTO dto){
        AttendanceResponseDTO  response = attendanceService.createAttendance(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<AttendanceResponseDTO> updateAttendance(@PathVariable Long id,
                                                                      @Valid @RequestBody AttendanceRequestDTO dto){
    return ResponseEntity.ok(attendanceService.updateAttendance(id, dto));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteAttendance(@PathVariable Long id){
        attendanceService.deleteAttendance(id);
        return ResponseEntity.noContent().build();
    }



}
