package com.ngo.event.service;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateExpenseRequest;
import com.ngo.event.dto.request.UpdateExpenseRequest;
import com.ngo.event.dto.response.ExpenseResponse;
import com.ngo.event.entity.enums.ExpenseCategory;
import org.springframework.data.domain.Pageable;

public interface EventExpenseService {

    ExpenseResponse createExpense(Long eventId, CreateExpenseRequest request);

    ExpenseResponse updateExpense(Long eventId, Long expenseId, UpdateExpenseRequest request);

    ExpenseResponse getExpense(Long eventId, Long expenseId);

    PageResponse<ExpenseResponse> getAllExpenses(Long eventId, ExpenseCategory expenseCategory, Pageable pageable);

    void deleteExpense(Long eventId, Long expenseId);
}
