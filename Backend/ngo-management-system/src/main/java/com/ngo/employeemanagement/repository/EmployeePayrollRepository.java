package com.ngo.employeemanagement.repository;

import com.ngo.employeemanagement.entity.EmployeePayroll;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeePayrollRepository extends JpaRepository<EmployeePayroll, Long> {

    Optional<EmployeePayroll> findByPayrollNumber(String payrollNumber);

    List<EmployeePayroll> findByEmployeeId(Long employeeId);

    List<EmployeePayroll> findByPayrollStatus(String payrollStatus);

    boolean existsByPayrollNumber(String payrollNumber);
}