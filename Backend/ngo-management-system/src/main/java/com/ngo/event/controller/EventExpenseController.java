package com.ngo.event.controller;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateExpenseRequest;
import com.ngo.event.dto.request.UpdateExpenseRequest;
import com.ngo.event.dto.response.ExpenseResponse;
import com.ngo.event.entity.enums.ExpenseCategory;
import com.ngo.event.service.EventExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST API for expenses incurred against a given {@code Event}.
 */
@RestController
@RequestMapping("/api/events/{eventId}/expenses")
@RequiredArgsConstructor
@Validated
public class EventExpenseController {

    private final EventExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseResponse> createExpense(
            @PathVariable Long eventId,
            @Valid @RequestBody CreateExpenseRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(expenseService.createExpense(eventId, request));
    }

    @PutMapping("/{expenseId}")
    public ResponseEntity<ExpenseResponse> updateExpense(
            @PathVariable Long eventId,
            @PathVariable Long expenseId,
            @Valid @RequestBody UpdateExpenseRequest request) {

        return ResponseEntity.ok(
                expenseService.updateExpense(eventId, expenseId, request));
    }

    @GetMapping("/{expenseId}")
    public ResponseEntity<ExpenseResponse> getExpense(
            @PathVariable Long eventId,
            @PathVariable Long expenseId) {

        return ResponseEntity.ok(
                expenseService.getExpense(eventId, expenseId));
    }

    @GetMapping
    public ResponseEntity<PageResponse<ExpenseResponse>> getAllExpenses(
            @PathVariable Long eventId,
            @RequestParam(required = false) ExpenseCategory expenseCategory,
            @PageableDefault(size = 20, sort = "expenseDate") Pageable pageable) {

        return ResponseEntity.ok(
                expenseService.getAllExpenses(eventId, expenseCategory, pageable));
    }

    @DeleteMapping("/{expenseId}")
    public ResponseEntity<Void> deleteExpense(
            @PathVariable Long eventId,
            @PathVariable Long expenseId) {

        expenseService.deleteExpense(eventId, expenseId);

        return ResponseEntity.noContent().build();
    }
}
