package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "vendors_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vendor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String vendorCode; // e.g. VND-2026-101
    private String category; // Printing & Supplies, IT Hardware, Catering, Medical Supplies, Transport
    private String contactPerson;
    private String phone;
    private String email;
    private String gstNumber;
    private String address;
    private String status; // Active, Preferred, Suspended

    // 2. Purchase Orders
    private String poNumber; // e.g. PO-2026-501
    private java.time.LocalDate poDate;
    private Double poAmount; // Purchase Order Amount (₹)
    private String poDetails; // Items / Scope of order
    private String poStatus; // Issued, Fulfilled, Pending, Cancelled

    // 3. Bills & Payments
    private String invoiceNumber; // Tax Invoice Number
    private Double totalBillAmount; // Total Billed Amount (₹)
    private Double paidAmount; // Paid Amount (₹)
    private Double pendingAmount; // Pending Balance Amount (₹)
    private String paymentStatus; // Paid, Partially Paid, Pending Payment
    private String paymentMode; // Bank Transfer, Cheque, UPI

    // 4. Vendor Performance
    private String performanceRating; // Dropdown: Excellent, Good, Average, Needs Improvement
    private String deliveryTimeliness; // e.g. 98% On-Time Delivery Rate
    private String qualityScore; // e.g. 100% Quality Verified
}
