package com.company.ems.controller;

import com.company.ems.dto.leave.LeaveRequestDTO;
import com.company.ems.dto.leave.LeaveResponseDTO;
import com.company.ems.entity.Leave;
import com.company.ems.repository.LeaveRepository;
import com.company.ems.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leave")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController (LeaveService leaveService){
        this.leaveService = leaveService;
    }
    @GetMapping
    public ResponseEntity<List<LeaveResponseDTO>> getAllLeave() {
        return ResponseEntity.ok(leaveService.getAllLeave());
    }

    @GetMapping ("/{id}")
    public ResponseEntity<LeaveResponseDTO> getLeaveById(@PathVariable Long id) {
        LeaveResponseDTO oneLeave = leaveService.getLeaveById(id);
        return ResponseEntity.status(200).body(oneLeave);
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<LeaveResponseDTO>> getLeaveByEmployeeId(@PathVariable Long employeeId) {
        List<LeaveResponseDTO> responseByEmployee = leaveService.getLeaveByEmployeeId(employeeId);
        return ResponseEntity.ok(responseByEmployee);
    }

    @PostMapping
    public ResponseEntity<LeaveResponseDTO> applyLeave(@Valid @RequestBody LeaveRequestDTO dto) {
        LeaveResponseDTO newLeave = leaveService.applyLeave(dto);
        return ResponseEntity.status(200).body(newLeave);

    }
    @PutMapping("/{id}/approved")
    public ResponseEntity<LeaveResponseDTO> approveLeave(@PathVariable Long id,
                                                          @RequestParam Long approverId) {
        LeaveResponseDTO approveLeave = leaveService.approveLeave(id, approverId);
        return ResponseEntity.status(200).body(approveLeave);

    }
    @PutMapping("/{id}/rejected")
    public ResponseEntity<LeaveResponseDTO> rejectLeave(@PathVariable Long id,  @RequestParam Long rejectId) {
        LeaveResponseDTO rejectLeave = leaveService.rejectLeave(id,rejectId);
        return ResponseEntity.status(200).body(rejectLeave);
    }

   @DeleteMapping("/{id}")
    public ResponseEntity<Void> delectLeave(@PathVariable Long id){
        leaveService.deleteLeave(id);
        return ResponseEntity.noContent().build();

   }


}
