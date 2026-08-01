package com.ngo.accounting.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.accounting.entity.Income;

@Repository
public interface IncomeRepository extends JpaRepository<Income, Long> {
    List<Income> findByIncomeDateBetweenOrderByIncomeDateDesc(LocalDate startDate, LocalDate endDate);
    List<Income> findByBankAccountBankAccountId(Long bankAccountId);
}
