package com.ngo.employeemanagement.service;

import com.ngo.employeemanagement.dto.request.EmployeeLeaveRequest;
import com.ngo.employeemanagement.dto.response.EmployeeLeaveResponse;

import java.util.List;

public interface EmployeeLeaveService {

    EmployeeLeaveResponse applyLeave(EmployeeLeaveRequest request);

    EmployeeLeaveResponse updateLeave(Long leaveId, EmployeeLeaveRequest request);

    EmployeeLeaveResponse getLeaveById(Long leaveId);

    List<EmployeeLeaveResponse> getAllLeaves();

    List<EmployeeLeaveResponse> getLeavesByEmployee(Long employeeId);

    void deleteLeave(Long leaveId);
}