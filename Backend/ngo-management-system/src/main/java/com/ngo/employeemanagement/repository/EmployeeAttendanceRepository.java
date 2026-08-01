package com.ngo.employeemanagement.repository;

import com.ngo.employeemanagement.entity.EmployeeAttendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeAttendanceRepository extends JpaRepository<EmployeeAttendance, Long> {

    List<EmployeeAttendance> findByEmployeeId(Long employeeId);

    List<EmployeeAttendance> findByAttendanceDate(LocalDate attendanceDate);

    List<EmployeeAttendance> findByAttendanceStatus(String attendanceStatus);

    List<EmployeeAttendance> findByEmployeeIdAndAttendanceDate(Long employeeId, LocalDate attendanceDate);
}