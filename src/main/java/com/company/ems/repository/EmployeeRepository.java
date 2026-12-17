package com.company.ems.repository;
import com.company.ems.entity.Employee;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    @Query("SELECT e.employeeCode FROM Employee e " +
            "WHERE e.employeeCode LIKE CONCAT(:prefix, '%') " +
            "ORDER BY e.employeeCode DESC")


    List<String> findLatestCodesByPrefix(String prefix, Pageable pageable);


    Optional<Employee>findByEmail(String email);
}
