package com.ngo.dashboard.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.dashboard.entity.ExpenseMaster;


@Repository
public interface ExpensesRepository extends JpaRepository<ExpenseMaster, Long> {


    List<ExpenseMaster> findByProjectId(Long projectId);


    List<ExpenseMaster> findByVendorId(Long vendorId);


    List<ExpenseMaster> findByExpenseCategory(String expenseCategory);


    List<ExpenseMaster> findByExpenseDate(LocalDate expenseDate);


    List<ExpenseMaster> findByExpenseDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

}