package com.ngo.vendormanagement.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorBillRequest {

    @NotNull(message = "Vendor Id is required")
    private Long vendorId;

    @NotBlank(message = "Bill Number is required")
    private String billNumber;

    private String invoiceNumber;

    @NotNull(message = "Bill Date is required")
    private LocalDate billDate;

    @NotNull(message = "Due Date is required")
    private LocalDate dueDate;

    @NotNull(message = "Bill Amount is required")
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal billAmount;

    @DecimalMin(value = "0.0")
    private BigDecimal taxAmount;

    @DecimalMin(value = "0.0")
    private BigDecimal totalAmount;

    @NotBlank(message = "Payment Method is required")
    private String paymentMethod;

    @NotBlank(message = "Status is required")
    private String status;

    @Size(max = 500)
    private String description;
}