package com.ngo.employeemanagement.service;

import com.ngo.employeemanagement.dto.request.EmployeePayrollRequest;
import com.ngo.employeemanagement.dto.response.EmployeePayrollResponse;

import java.util.List;

public interface EmployeePayrollService {

    EmployeePayrollResponse createPayroll(EmployeePayrollRequest request);

    EmployeePayrollResponse updatePayroll(Long payrollId, EmployeePayrollRequest request);

    EmployeePayrollResponse getPayrollById(Long payrollId);

    List<EmployeePayrollResponse> getAllPayrolls();

    List<EmployeePayrollResponse> getPayrollByEmployee(Long employeeId);

    void deletePayroll(Long payrollId);
}