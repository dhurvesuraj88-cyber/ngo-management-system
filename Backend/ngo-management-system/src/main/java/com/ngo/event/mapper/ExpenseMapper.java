package com.ngo.event.mapper;

import com.ngo.event.dto.request.CreateExpenseRequest;
import com.ngo.event.dto.request.UpdateExpenseRequest;
import com.ngo.event.dto.response.ExpenseResponse;
import com.ngo.event.entity.EventExpense;
import org.springframework.stereotype.Component;

@Component
public class ExpenseMapper {

    public EventExpense toEntity(CreateExpenseRequest request) {

        if (request == null) {
            return null;
        }

        return EventExpense.builder()
                .expenseCategory(request.getExpenseCategory())
                .expenseTitle(request.getExpenseTitle())
                .vendorName(request.getVendorName())
                .invoiceNumber(request.getInvoiceNumber())
                .paymentMode(request.getPaymentMode())
                .amount(request.getAmount())
                .expenseDate(request.getExpenseDate())
                .remarks(request.getRemarks())
                .build();
    }

    public void updateEntity(UpdateExpenseRequest request, EventExpense entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getExpenseCategory() != null) {
            entity.setExpenseCategory(request.getExpenseCategory());
        }
        if (request.getExpenseTitle() != null) {
            entity.setExpenseTitle(request.getExpenseTitle());
        }
        if (request.getVendorName() != null) {
            entity.setVendorName(request.getVendorName());
        }
        if (request.getInvoiceNumber() != null) {
            entity.setInvoiceNumber(request.getInvoiceNumber());
        }
        if (request.getPaymentMode() != null) {
            entity.setPaymentMode(request.getPaymentMode());
        }
        if (request.getAmount() != null) {
            entity.setAmount(request.getAmount());
        }
        if (request.getExpenseDate() != null) {
            entity.setExpenseDate(request.getExpenseDate());
        }
        if (request.getRemarks() != null) {
            entity.setRemarks(request.getRemarks());
        }
    }

    public ExpenseResponse toResponse(EventExpense entity) {

        if (entity == null) {
            return null;
        }

        return ExpenseResponse.builder()
                .id(entity.getId())
                .eventId(entity.getEvent() != null ? entity.getEvent().getId() : null)
                .expenseCategory(entity.getExpenseCategory())
                .expenseTitle(entity.getExpenseTitle())
                .vendorName(entity.getVendorName())
                .invoiceNumber(entity.getInvoiceNumber())
                .paymentMode(entity.getPaymentMode())
                .amount(entity.getAmount())
                .expenseDate(entity.getExpenseDate())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
