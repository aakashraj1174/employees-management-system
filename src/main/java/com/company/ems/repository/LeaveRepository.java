package com.company.ems.repository;

import com.company.ems.entity.Leave;
import com.company.ems.entity.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Long> {


    List<Leave> findByEmployeeId(Long employeeId);
    List<Leave> findByLeaveStatus(LeaveStatus leaveStatus);

}
