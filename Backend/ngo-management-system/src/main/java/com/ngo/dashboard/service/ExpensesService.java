package com.ngo.dashboard.service;

import java.time.LocalDate;
import java.util.List;

import com.ngo.dashboard.entity.ExpenseMaster;


public interface ExpensesService {


    ExpenseMaster createExpense(ExpenseMaster expense);


    List<ExpenseMaster> getAllExpenses();


    ExpenseMaster getExpenseById(Long id);


    ExpenseMaster updateExpense(
            Long id,
            ExpenseMaster expense
    );


    void deleteExpense(Long id);


    List<ExpenseMaster> getExpensesByProject(
            Long projectId
    );


    List<ExpenseMaster> getExpensesByVendor(
            Long vendorId
    );


    List<ExpenseMaster> getExpensesByDateRange(
            LocalDate startDate,
            LocalDate endDate
    );

}