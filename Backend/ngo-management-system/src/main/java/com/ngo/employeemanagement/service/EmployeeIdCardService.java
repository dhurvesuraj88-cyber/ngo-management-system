package com.ngo.employeemanagement.service;

import com.ngo.employeemanagement.dto.request.EmployeeIdCardRequest;
import com.ngo.employeemanagement.dto.response.EmployeeIdCardResponse;

import java.util.List;

public interface EmployeeIdCardService {

    EmployeeIdCardResponse createIdCard(EmployeeIdCardRequest request);

    EmployeeIdCardResponse updateIdCard(Long idCardId, EmployeeIdCardRequest request);

    EmployeeIdCardResponse getIdCardById(Long idCardId);

    List<EmployeeIdCardResponse> getAllIdCards();

    List<EmployeeIdCardResponse> getIdCardsByEmployee(Long employeeId);

    void deleteIdCard(Long idCardId);
}