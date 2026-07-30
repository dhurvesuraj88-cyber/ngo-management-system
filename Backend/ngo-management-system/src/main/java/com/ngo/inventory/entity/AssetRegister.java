package com.ngo.inventory.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.ngo.inventory.enums.AssetCondition;
import com.ngo.inventory.enums.AssetStatus;
import com.ngo.inventory.enums.AssetType;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "asset_register_master",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "asset_tag"),
        @UniqueConstraint(columnNames = "serial_number")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssetRegister {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "asset_id")
    private Long assetId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_id", nullable = false, unique = true)
    private InventoryMaster inventory;

    @Column(name = "asset_tag", nullable = false, unique = true, length = 50)
    private String assetTag;

    @Enumerated(EnumType.STRING)
    @Column(name = "asset_type", nullable = false)
    private AssetType assetType;

    @Column(name = "asset_name", length = 150)
    private String assetName;

    @Column(name = "brand", length = 100)
    private String brand;

    @Column(name = "model_number", length = 100)
    private String modelNumber;

    @Column(name = "serial_number", unique = true, length = 100)
    private String serialNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "asset_condition", nullable = false)
    private AssetCondition assetCondition;

    @Enumerated(EnumType.STRING)
    @Column(name = "asset_status", nullable = false)
    private AssetStatus assetStatus;

    @Column(name = "purchase_date")
    private LocalDate purchaseDate;

    @Column(name = "warranty_expiry_date")
    private LocalDate warrantyExpiryDate;

    @Column(name = "assigned_to", length = 150)
    private String assignedTo;

    @Column(name = "assigned_date")
    private LocalDate assignedDate;

    @Column(name = "asset_location", length = 150)
    private String assetLocation;

    @Column(name = "vendor_name", length = 150)
    private String vendorName;

    @Column(name = "depreciation_rate")
    private Double depreciationRate;

    @Column(name = "remarks", length = 500)
    private String remarks;

    @Column(name = "created_by", length = 100)
    private String createdBy;

    @Column(name = "updated_by", length = 100)
    private String updatedBy;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}