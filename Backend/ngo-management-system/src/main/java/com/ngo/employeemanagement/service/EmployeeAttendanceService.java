package com.ngo.employeemanagement.service;

import com.ngo.employeemanagement.dto.request.EmployeeAttendanceRequest;
import com.ngo.employeemanagement.dto.response.EmployeeAttendanceResponse;

import java.util.List;

public interface EmployeeAttendanceService {

    EmployeeAttendanceResponse createAttendance(EmployeeAttendanceRequest request);

    EmployeeAttendanceResponse updateAttendance(Long attendanceId,
                                                EmployeeAttendanceRequest request);

    EmployeeAttendanceResponse getAttendanceById(Long attendanceId);

    List<EmployeeAttendanceResponse> getAllAttendance();

    List<EmployeeAttendanceResponse> getAttendanceByEmployee(Long employeeId);

    void deleteAttendance(Long attendanceId);
}