package com.ngo.inventory.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.ngo.inventory.enums.InventoryCategory;
import com.ngo.inventory.enums.InventoryStatus;
import com.ngo.inventory.enums.UnitType;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(
    name = "inventory_master",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "inventory_code")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryMaster {

	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "inventory_id")
	    private Long inventoryId;

	   
	    @NotBlank(message = "Inventory code is required")
	    @Column(name = "inventory_code", nullable = false, length = 30, unique = true)
	    private String inventoryCode;

	    @NotNull(message = "Category is required")
	    @Enumerated(EnumType.STRING)
	    @Column(name = "category", nullable = false)
	    private InventoryCategory category;

	  

	    @Column(name = "sub_category", length = 100)
	    private String subCategory;

	    @Column(name = "description", length = 500)
	    private String description;

	    @NotNull(message = "Quantity is required")
	    @PositiveOrZero
	    @Column(name = "quantity", nullable = false)
	    private Integer quantity;

	    @NotNull(message = "Unit is required")
	    @Enumerated(EnumType.STRING)
	    @Column(name = "unit", nullable = false)
	    private UnitType unit;

	    @Min(0)
	    @Column(name = "minimum_stock")
	    private Integer minimumStock;

	    @Min(0)
	    @Column(name = "maximum_stock")
	    private Integer maximumStock;

	    @Min(0)
	    @Column(name = "reorder_level")
	    private Integer reorderLevel;

	    @Column(name = "purchase_price", precision = 12, scale = 2)
	    private BigDecimal purchasePrice;

	    @Column(name = "donation_flag")
	    private Boolean donationFlag;

	    @Column(name = "supplier_name", length = 150)
	    private String supplierName;

	
	    @Column(name = "expiry_required")
	    private Boolean expiryRequired;


	    @NotNull(message = "Status is required")
	    @Enumerated(EnumType.STRING)
	    @Column(name = "status", nullable = false)
	    private InventoryStatus status;


	    @Column(name = "created_by", length = 100, updatable = false)
	    private String createdBy;

	    @Column(name = "updated_by", length = 100)
	    private String updatedBy;

	    @Column(name = "created_date", updatable = false)
	    private LocalDateTime createdDate;

	    @Column(name = "updated_date")
	    private LocalDateTime updatedDate;

	    @PrePersist
	    public void prePersist() {
	        this.createdDate = LocalDateTime.now();
	        this.updatedDate = LocalDateTime.now();

	        if (this.status == null) {
	            this.status = InventoryStatus.ACTIVE;
	        }

	        if (this.quantity == null) {
	            this.quantity = 0;
	        }

	        if (this.minimumStock == null) {
	            this.minimumStock = 0;
	        }

	        if (this.maximumStock == null) {
	            this.maximumStock = 0;
	        }

	        if (this.reorderLevel == null) {
	            this.reorderLevel = 0;
	        }

	        if (this.donationFlag == null) {
	            this.donationFlag = false;
	        }

	        if (this.expiryRequired == null) {
	            this.expiryRequired = false;
	        }
	    }

	    @PreUpdate
	    public void preUpdate() {
	        this.updatedDate = LocalDateTime.now();
	    }
}
