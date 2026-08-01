package com.ngo.employeemanagement.serviceimpl;

import com.ngo.employeemanagement.dto.request.EmployeePerformanceRequest;
import com.ngo.employeemanagement.dto.response.EmployeePerformanceResponse;
import com.ngo.employeemanagement.entity.EmployeePerformance;
import com.ngo.employeemanagement.entity.PerformanceStatus;
import com.ngo.employeemanagement.repository.EmployeePerformanceRepository;
import com.ngo.employeemanagement.service.EmployeePerformanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeePerformanceServiceImpl implements EmployeePerformanceService {

    private final EmployeePerformanceRepository employeePerformanceRepository;

    @Override
    public EmployeePerformanceResponse createPerformance(EmployeePerformanceRequest request) {

        EmployeePerformance performance = new EmployeePerformance();

        BeanUtils.copyProperties(request, performance);

        if (request.getPerformanceStatus() != null) {
            performance.setPerformanceStatus(
                    PerformanceStatus.valueOf(request.getPerformanceStatus().toUpperCase()));
        }

        EmployeePerformance savedPerformance = employeePerformanceRepository.save(performance);

        return mapToResponse(savedPerformance);
    }

    @Override
    public EmployeePerformanceResponse updatePerformance(Long performanceId,
                                                         EmployeePerformanceRequest request) {

        EmployeePerformance performance = employeePerformanceRepository.findById(performanceId)
                .orElseThrow(() -> new RuntimeException("Employee Performance not found."));

        BeanUtils.copyProperties(request, performance, "performanceId", "createdAt");

        if (request.getPerformanceStatus() != null) {
            performance.setPerformanceStatus(
                    PerformanceStatus.valueOf(request.getPerformanceStatus().toUpperCase()));
        }

        EmployeePerformance updatedPerformance = employeePerformanceRepository.save(performance);

        return mapToResponse(updatedPerformance);
    }

    @Override
    public EmployeePerformanceResponse getPerformanceById(Long performanceId) {

        EmployeePerformance performance = employeePerformanceRepository.findById(performanceId)
                .orElseThrow(() -> new RuntimeException("Employee Performance not found."));

        return mapToResponse(performance);
    }

    @Override
    public List<EmployeePerformanceResponse> getAllPerformance() {

        return employeePerformanceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeePerformanceResponse> getPerformanceByEmployee(Long employeeId) {

        return employeePerformanceRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deletePerformance(Long performanceId) {

        EmployeePerformance performance = employeePerformanceRepository.findById(performanceId)
                .orElseThrow(() -> new RuntimeException("Employee Performance not found."));

        employeePerformanceRepository.delete(performance);
    }

    private EmployeePerformanceResponse mapToResponse(EmployeePerformance performance) {

        EmployeePerformanceResponse response = new EmployeePerformanceResponse();

        BeanUtils.copyProperties(performance, response);

        if (performance.getPerformanceStatus() != null) {
            response.setPerformanceStatus(performance.getPerformanceStatus().name());
        }

        return response;
    }
}