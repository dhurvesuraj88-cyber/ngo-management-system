package com.ngo.employeemanagement.service;

import com.ngo.employeemanagement.dto.request.EmployeePerformanceRequest;
import com.ngo.employeemanagement.dto.response.EmployeePerformanceResponse;

import java.util.List;

public interface EmployeePerformanceService {

    EmployeePerformanceResponse createPerformance(EmployeePerformanceRequest request);

    EmployeePerformanceResponse updatePerformance(Long performanceId, EmployeePerformanceRequest request);

    EmployeePerformanceResponse getPerformanceById(Long performanceId);

    List<EmployeePerformanceResponse> getAllPerformance();

    List<EmployeePerformanceResponse> getPerformanceByEmployee(Long employeeId);

    void deletePerformance(Long performanceId);
}