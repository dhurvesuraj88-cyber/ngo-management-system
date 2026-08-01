package com.ngo.employeemanagement.serviceimpl;

import com.ngo.employeemanagement.dto.request.EmployeeIdCardRequest;
import com.ngo.employeemanagement.dto.response.EmployeeIdCardResponse;
import com.ngo.employeemanagement.entity.EmployeeIdCard;
import com.ngo.employeemanagement.entity.IdCardStatus;
import com.ngo.employeemanagement.repository.EmployeeIdCardRepository;
import com.ngo.employeemanagement.service.EmployeeIdCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeIdCardServiceImpl implements EmployeeIdCardService {

    private final EmployeeIdCardRepository employeeIdCardRepository;

    @Override
    public EmployeeIdCardResponse createIdCard(EmployeeIdCardRequest request) {

        if (employeeIdCardRepository.existsByCardNumber(request.getCardNumber())) {
            throw new RuntimeException("Card Number already exists.");
        }

        EmployeeIdCard idCard = new EmployeeIdCard();

        BeanUtils.copyProperties(request, idCard);

        if (request.getStatus() != null) {
            idCard.setStatus(
                    IdCardStatus.valueOf(request.getStatus().toUpperCase()));
        }

        EmployeeIdCard savedIdCard = employeeIdCardRepository.save(idCard);

        return mapToResponse(savedIdCard);
    }

    @Override
    public EmployeeIdCardResponse updateIdCard(Long idCardId,
                                               EmployeeIdCardRequest request) {

        EmployeeIdCard idCard = employeeIdCardRepository.findById(idCardId)
                .orElseThrow(() -> new RuntimeException("Employee ID Card not found."));

        BeanUtils.copyProperties(request, idCard,
                "idCardId", "createdAt");

        if (request.getStatus() != null) {
            idCard.setStatus(
                    IdCardStatus.valueOf(request.getStatus().toUpperCase()));
        }

        EmployeeIdCard updatedIdCard = employeeIdCardRepository.save(idCard);

        return mapToResponse(updatedIdCard);
    }

    @Override
    public EmployeeIdCardResponse getIdCardById(Long idCardId) {

        EmployeeIdCard idCard = employeeIdCardRepository.findById(idCardId)
                .orElseThrow(() -> new RuntimeException("Employee ID Card not found."));

        return mapToResponse(idCard);
    }

    @Override
    public List<EmployeeIdCardResponse> getAllIdCards() {

        return employeeIdCardRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeIdCardResponse> getIdCardsByEmployee(Long employeeId) {

        return employeeIdCardRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteIdCard(Long idCardId) {

        EmployeeIdCard idCard = employeeIdCardRepository.findById(idCardId)
                .orElseThrow(() -> new RuntimeException("Employee ID Card not found."));

        employeeIdCardRepository.delete(idCard);
    }

    private EmployeeIdCardResponse mapToResponse(EmployeeIdCard idCard) {

        EmployeeIdCardResponse response = new EmployeeIdCardResponse();

        BeanUtils.copyProperties(idCard, response);

        if (idCard.getStatus() != null) {
            response.setStatus(idCard.getStatus().name());
        }

        return response;
    }
}