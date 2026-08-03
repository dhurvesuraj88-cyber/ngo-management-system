package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "csr_fund_utilization_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CsrFundUtilization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String voucherNumber;
    private String corporatePartner;
    private String csrProject;
    private String expenseCategory; // Direct Project Equipment, Training & Capacity, Admin & Auditing, Logistics
    private Double amountSpent;
    private LocalDate transactionDate;
    private String invoiceNumber;
    private String status; // Approved, Verified, Pending Audit
}
