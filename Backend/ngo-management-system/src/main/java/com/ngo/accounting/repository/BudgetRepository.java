package com.ngo.accounting.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.accounting.entity.Budget;

@Repository
public interface BudgetRepository extends JpaRepository<Budget, Long> {
    List<Budget> findByFiscalYear(String fiscalYear);
    List<Budget> findByProjectName(String projectName);
}
