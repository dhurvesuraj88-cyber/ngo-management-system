package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "finance_records_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FinanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String voucherNo;
    private String type; // Income, Expense
    private String category; // Grant, Donation, Event, Office Operations, Salaries, Relief Kits
    private Double amount;
    private LocalDate transactionDate;
    private String description;
    private String paymentMethod;
    private String status; // Approved, Pending, Rejected
}
