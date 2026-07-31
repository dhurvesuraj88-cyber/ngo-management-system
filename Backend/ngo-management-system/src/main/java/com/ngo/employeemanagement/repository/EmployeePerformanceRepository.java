package com.ngo.employeemanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ngo.employeemanagement.entity.EmployeePerformance;
import com.ngo.employeemanagement.entity.PerformanceStatus;

public interface EmployeePerformanceRepository extends JpaRepository<EmployeePerformance, Long> {

    List<EmployeePerformance> findByEmployeeId(Long employeeId);

    List<EmployeePerformance> findByPerformanceStatus(PerformanceStatus performanceStatus);

    List<EmployeePerformance> findByReviewedBy(String reviewedBy);
}