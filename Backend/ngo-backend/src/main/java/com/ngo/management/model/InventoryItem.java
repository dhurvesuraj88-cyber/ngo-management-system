package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "inventory_items_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private String category; // Food, Medical Kits, Laptops, Furniture, Books
    private Integer quantity;
    private String unit; // Units, Boxes, Kg, Sets
    private String warehouse;
    private Double estimatedValue;
    private String status; // In Stock, Low Stock, Distributed

    // New Requested Stock Issue & Return Fields
    private Integer issuedQuantity; // Quantity issued / dispatched to field
    private String issuedTo; // Target campaign, project or beneficiary
    private java.time.LocalDate issueDate; // Stock issuance date
    private Integer returnedQuantity; // Quantity returned back to warehouse
    private java.time.LocalDate returnDate; // Stock return date
    private String returnCondition; // Good Condition, Damaged / Maintenance Needed
}
