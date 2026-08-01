package com.ngo.employeemanagement.serviceimpl;

import com.ngo.employeemanagement.dto.request.EmployeePayrollRequest;
import com.ngo.employeemanagement.dto.response.EmployeePayrollResponse;
import com.ngo.employeemanagement.entity.EmployeePayroll;
import com.ngo.employeemanagement.entity.PayrollStatus;
import com.ngo.employeemanagement.repository.EmployeePayrollRepository;
import com.ngo.employeemanagement.service.EmployeePayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeePayrollServiceImpl implements EmployeePayrollService {

    private final EmployeePayrollRepository employeePayrollRepository;

    @Override
    public EmployeePayrollResponse createPayroll(EmployeePayrollRequest request) {

        if (employeePayrollRepository.existsByPayrollNumber(request.getPayrollNumber())) {
            throw new RuntimeException("Payroll Number already exists.");
        }

        EmployeePayroll payroll = new EmployeePayroll();

        BeanUtils.copyProperties(request, payroll);

        if (request.getPayrollStatus() != null) {
            payroll.setPayrollStatus(
                    PayrollStatus.valueOf(request.getPayrollStatus().toUpperCase()));
        }

        EmployeePayroll savedPayroll = employeePayrollRepository.save(payroll);

        return mapToResponse(savedPayroll);
    }

    @Override
    public EmployeePayrollResponse updatePayroll(Long payrollId, EmployeePayrollRequest request) {

        EmployeePayroll payroll = employeePayrollRepository.findById(payrollId)
                .orElseThrow(() -> new RuntimeException("Payroll record not found."));

        BeanUtils.copyProperties(request, payroll,
                "payrollId", "createdAt");

        if (request.getPayrollStatus() != null) {
            payroll.setPayrollStatus(
                    PayrollStatus.valueOf(request.getPayrollStatus().toUpperCase()));
        }

        EmployeePayroll updatedPayroll = employeePayrollRepository.save(payroll);

        return mapToResponse(updatedPayroll);
    }

    @Override
    public EmployeePayrollResponse getPayrollById(Long payrollId) {

        EmployeePayroll payroll = employeePayrollRepository.findById(payrollId)
                .orElseThrow(() -> new RuntimeException("Payroll record not found."));

        return mapToResponse(payroll);
    }

    @Override
    public List<EmployeePayrollResponse> getAllPayrolls() {

        return employeePayrollRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeePayrollResponse> getPayrollByEmployee(Long employeeId) {

        return employeePayrollRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deletePayroll(Long payrollId) {

        EmployeePayroll payroll = employeePayrollRepository.findById(payrollId)
                .orElseThrow(() -> new RuntimeException("Payroll record not found."));

        employeePayrollRepository.delete(payroll);
    }

    private EmployeePayrollResponse mapToResponse(EmployeePayroll payroll) {

        EmployeePayrollResponse response = new EmployeePayrollResponse();

        BeanUtils.copyProperties(payroll, response);

        if (payroll.getPayrollStatus() != null) {
            response.setPayrollStatus(payroll.getPayrollStatus().name());
        }

        return response;
    }
}