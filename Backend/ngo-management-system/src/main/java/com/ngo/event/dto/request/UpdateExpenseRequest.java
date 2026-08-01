package com.ngo.event.dto.request;

import com.ngo.event.entity.enums.ExpenseCategory;
import com.ngo.event.entity.enums.PaymentMode;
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
public class UpdateExpenseRequest {

    private ExpenseCategory expenseCategory;

    @Size(max = 255)
    private String expenseTitle;

    @Size(max = 255)
    private String vendorName;

    @Size(max = 100)
    private String invoiceNumber;

    private PaymentMode paymentMode;

    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    private LocalDate expenseDate;

    private String remarks;
}
