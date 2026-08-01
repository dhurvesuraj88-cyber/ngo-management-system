package com.ngo.employeemanagement.repository;

import com.ngo.employeemanagement.entity.EmployeeLeave;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeLeaveRepository extends JpaRepository<EmployeeLeave, Long> {

    List<EmployeeLeave> findByEmployeeId(Long employeeId);

    List<EmployeeLeave> findByLeaveStatus(String leaveStatus);

    List<EmployeeLeave> findByLeaveType(String leaveType);
}