package com.ngo.employeemanagement.service;

import com.ngo.employeemanagement.dto.request.EmployeeRequest;
import com.ngo.employeemanagement.dto.response.EmployeeResponse;

import java.util.List;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest request);

    EmployeeResponse updateEmployee(Long employeeId, EmployeeRequest request);

    EmployeeResponse getEmployeeById(Long employeeId);

    List<EmployeeResponse> getAllEmployees();

    List<EmployeeResponse> getEmployeesByDepartment(String department);

    void deleteEmployee(Long employeeId);
}