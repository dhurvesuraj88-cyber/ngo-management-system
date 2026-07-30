package com.ngo.inventory.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.ngo.inventory.enums.ReturnCondition;
import com.ngo.inventory.enums.ReturnStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(
    name = "inventory_return_master",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "return_number")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryReturn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "return_id")
    private Long returnId;

    @Column(name = "return_number", nullable = false, unique = true, updatable = false, length = 50)
    private String returnNumber;

    @NotNull(message = "Inventory issue is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "issue_id", nullable = false)
    private InventoryIssue inventoryIssue;

   

    @NotNull(message = "Returned by is required")
    @Column(name = "returned_by", nullable = false)
    private Long returnedBy;

    @NotNull(message = "Return quantity is required")
    @Positive(message = "Return quantity must be greater than zero")
    @Column(name = "return_quantity", nullable = false)
    private Integer returnQuantity;

    @NotNull(message = "Return date is required")
    @Column(name = "return_date", nullable = false)
    private LocalDate returnDate;

    @NotNull(message = "Return condition is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "return_condition", nullable = false, length = 20)
    private ReturnCondition returnCondition;

    @NotNull(message = "Return status is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ReturnStatus status;

    @Column(name = "received_by")
    private Long receivedBy;

    @Column(name = "received_date")
    private LocalDateTime receivedDate;
    
    @Column(name = "return_reason", length = 255)
    private String returnReason;
    
    @Column(name = "returned_by_name", length = 150)
    private String returnedByName;
    
    @Column(name = "received_by_name", length = 150)
    private String receivedByName;
    
    @Column(name = "inspection_remarks", length = 500)
    private String inspectionRemarks;

    @Column(name = "remarks", length = 500)
    private String remarks;

    @Column(name = "created_by", length = 100, updatable = false)
    private String createdBy;

    @Column(name = "updated_by", length = 100)
    private String updatedBy;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {

      

        if (this.returnDate == null) {
            this.returnDate = LocalDate.now();
        }

        if (this.status == null) {
            this.status = ReturnStatus.RETURNED;
        }

        if (this.returnNumber == null || this.returnNumber.isBlank()) {
            this.returnNumber = "RET-" + System.currentTimeMillis();
        }
    }

   
    
}