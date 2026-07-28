package com.ngo.event.service.impl;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateExpenseRequest;
import com.ngo.event.dto.request.UpdateExpenseRequest;
import com.ngo.event.dto.response.ExpenseResponse;
import com.ngo.event.entity.Event;
import com.ngo.event.entity.EventExpense;
import com.ngo.event.entity.enums.ExpenseCategory;
import com.ngo.event.exception.ResourceNotFoundException;
import com.ngo.event.mapper.ExpenseMapper;
import com.ngo.event.repository.EventExpenseRepository;
import com.ngo.event.repository.EventRepository;
import com.ngo.event.service.EventExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class EventExpenseServiceImpl implements EventExpenseService {

    private final EventRepository eventRepository;
    private final EventExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;

    // ============================================================
    // PRIVATE HELPER
    // ============================================================

    private Event getEventEntity(Long eventId) {

        return eventRepository.findByIdAndDeletedFalse(eventId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Event", eventId));
    }

    private EventExpense getExpenseEntity(Long eventId, Long expenseId) {

        return expenseRepository.findByEventIdAndIdAndDeletedFalse(eventId, expenseId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Expense", expenseId));
    }

    // ============================================================
    // EXPENSE CRUD
    // ============================================================

    @Override
    public ExpenseResponse createExpense(Long eventId, CreateExpenseRequest request) {

        Event event = getEventEntity(eventId);

        EventExpense expense = expenseMapper.toEntity(request);
        expense.setEvent(event);

        expense = expenseRepository.save(expense);

        return expenseMapper.toResponse(expense);
    }

    @Override
    public ExpenseResponse updateExpense(Long eventId, Long expenseId, UpdateExpenseRequest request) {

        getEventEntity(eventId);

        EventExpense expense = getExpenseEntity(eventId, expenseId);

        expenseMapper.updateEntity(request, expense);

        expense = expenseRepository.save(expense);

        return expenseMapper.toResponse(expense);
    }

    @Override
    @Transactional(readOnly = true)
    public ExpenseResponse getExpense(Long eventId, Long expenseId) {

        getEventEntity(eventId);

        return expenseMapper.toResponse(getExpenseEntity(eventId, expenseId));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ExpenseResponse> getAllExpenses(Long eventId, ExpenseCategory expenseCategory, Pageable pageable) {

        getEventEntity(eventId);

        Page<EventExpense> page = expenseCategory != null
                ? expenseRepository.findByEventIdAndExpenseCategoryAndDeletedFalse(eventId, expenseCategory, pageable)
                : expenseRepository.findByEventIdAndDeletedFalse(eventId, pageable);

        return PageResponse.from(page.map(expenseMapper::toResponse));
    }

    @Override
    public void deleteExpense(Long eventId, Long expenseId) {

        getEventEntity(eventId);

        EventExpense expense = getExpenseEntity(eventId, expenseId);

        expense.setDeleted(true);

        expenseRepository.save(expense);
    }
}
