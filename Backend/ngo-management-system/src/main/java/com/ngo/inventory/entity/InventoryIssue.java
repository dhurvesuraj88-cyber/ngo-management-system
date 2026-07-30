package com.ngo.inventory.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.ngo.inventory.enums.IssueStatus;
import com.ngo.inventory.enums.IssueType;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(
    name = "inventory_issue_master",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "issue_number")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryIssue {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "issue_id")
    private Long issueId;


    @Column(name = "issue_number", nullable = false, unique = true, updatable = false, length = 50)
    private String issueNumber;


    // Inventory Item
    @NotNull(message = "Inventory is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_id", nullable = false)
    private InventoryMaster inventory;


    /*
       BENEFICIARY / EMPLOYEE / PROJECT
    */
    @NotNull(message = "Issue type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "issue_type", nullable = false, length = 40)
    private IssueType issueType;


    @Column(name = "issued_to_name", length = 150)
    private String issuedToName;
    /*
       ID of beneficiary / employee / project
    */
    @NotNull(message = "Issued to is required")
    @Column(name = "issued_to_id", nullable = false)
    private Long issuedToId;



    @NotNull(message = "Quantity is required")
    @Positive(message = "Quantity must be greater than zero")
    @Column(name = "quantity", nullable = false)
    private Integer quantity;


    @NotNull(message = "Issue date is required")
    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;


    @NotNull(message = "Issue status is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false ,length = 20)
    private IssueStatus status;



    // Purpose of issuing inventory
    @Column(name = "purpose", length = 255)
    private String purpose;



    // Person who approved issue
    @Column(name = "approved_by")
    private Long approvedBy;



    @Column(name = "approved_date")
    private LocalDateTime approvedDate;



    // Person who actually issued item
    @Column(name = "issued_by")
    private Long issuedBy;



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
    public void prePersist(){

       


        if(this.issueDate == null){
            this.issueDate = LocalDate.now();
        }


        if(this.status == null){
            this.status = IssueStatus.REQUESTED;
        }
        
        if (issueNumber == null || issueNumber.isBlank()) {
            issueNumber = "ISS-" + System.currentTimeMillis();
        }

    }



    @PreUpdate
    public void preUpdate(){

        this.updatedAt = LocalDateTime.now();

    }

}