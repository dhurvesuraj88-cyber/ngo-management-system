package com.ngo.dashboard.serviceIMPL;


import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.dashboard.entity.ExpenseMaster;
import com.ngo.dashboard.repository.ExpensesRepository;
import com.ngo.dashboard.service.ExpensesService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ExpensesServiceImpl implements ExpensesService {


    private final ExpensesRepository expenseRepository;



    @Override
    public ExpenseMaster createExpense(
            ExpenseMaster expense) {

        return expenseRepository.save(expense);
    }




    @Override
    public List<ExpenseMaster> getAllExpenses() {

        return expenseRepository.findAll();
    }




    @Override
    public ExpenseMaster getExpenseById(Long id) {

        return expenseRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                        "Expense not found with id : " + id
                    )
                );
    }





    @Override
    public ExpenseMaster updateExpense(
            Long id,
            ExpenseMaster expense) {


        ExpenseMaster existing = getExpenseById(id);


        existing.setExpenseCategory(
                expense.getExpenseCategory()
        );

        existing.setAmount(
                expense.getAmount()
        );

        existing.setExpenseDate(
                expense.getExpenseDate()
        );

        existing.setProjectId(
                expense.getProjectId()
        );

        existing.setVendorId(
                expense.getVendorId()
        );

        existing.setRemarks(
                expense.getRemarks()
        );


        return expenseRepository.save(existing);
    }





    @Override
    public void deleteExpense(Long id) {

        ExpenseMaster expense = getExpenseById(id);

        expenseRepository.delete(expense);
    }





    @Override
    public List<ExpenseMaster> getExpensesByProject(
            Long projectId) {

        return expenseRepository.findByProjectId(projectId);
    }





    @Override
    public List<ExpenseMaster> getExpensesByVendor(
            Long vendorId) {

        return expenseRepository.findByVendorId(vendorId);
    }





    @Override
    public List<ExpenseMaster> getExpensesByDateRange(
            LocalDate startDate,
            LocalDate endDate) {


        return expenseRepository.findByExpenseDateBetween(
                startDate,
                endDate
        );
    }

}