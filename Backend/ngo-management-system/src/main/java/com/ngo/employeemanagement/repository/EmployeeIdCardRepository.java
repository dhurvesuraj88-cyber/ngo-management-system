package com.ngo.employeemanagement.repository;

import com.ngo.employeemanagement.entity.EmployeeIdCard;
import com.ngo.employeemanagement.entity.IdCardStatus;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeIdCardRepository extends JpaRepository<EmployeeIdCard, Long> {

    Optional<EmployeeIdCard> findByCardNumber(String cardNumber);

    List<EmployeeIdCard> findByEmployeeId(Long employeeId);

    List<EmployeeIdCard> findByStatus(IdCardStatus status);

    boolean existsByCardNumber(String cardNumber);
}