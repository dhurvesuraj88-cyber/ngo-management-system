package com.ngo.event.dto.request;

import com.ngo.event.entity.enums.ExpenseCategory;
import com.ngo.event.entity.enums.PaymentMode;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateExpenseRequest {

    @NotNull(message = "Expense category is required")
    private ExpenseCategory expenseCategory;

    @NotBlank(message = "Expense title is required")
    @Size(max = 255)
    private String expenseTitle;

    @Size(max = 255)
    private String vendorName;

    @Size(max = 100)
    private String invoiceNumber;

    @NotNull(message = "Payment mode is required")
    private PaymentMode paymentMode;

    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @NotNull(message = "Expense date is required")
    private LocalDate expenseDate;

    private String remarks;
}
