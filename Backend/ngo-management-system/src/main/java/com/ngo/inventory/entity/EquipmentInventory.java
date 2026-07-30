package com.ngo.inventory.entity;

import java.time.LocalDate;

import com.ngo.inventory.enums.EquipmentCondition;
import com.ngo.inventory.enums.EquipmentName;
import com.ngo.inventory.enums.EquipmentStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "equipment_inventory_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EquipmentInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "equipment_id")
    private Long equipmentId;


    @NotNull(message = "Inventory is required")
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_id", nullable = false, unique = true)
    private InventoryMaster inventory;

    
    @NotNull(message = "Equipment name is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "equipment_name", nullable = false)
    private EquipmentName equipmentName;


    @Column(name = "brand", length = 100)
    private String brand;


    @Column(name = "model_number", length = 100)
    private String modelNumber;


    @Column(name = "serial_number", length = 100, unique = true)
    private String serialNumber;


    @Column(name = "warranty_expiry")
    private LocalDate warrantyExpiry;

    @Column(name = "assigned_to", length = 100)
    private String assignedTo;

    @Column(name = "maintenance_due")
    private LocalDate maintenanceDue;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "equipment_condition")
    private EquipmentCondition equipmentCondition;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "equipment_status")
    private EquipmentStatus equipmentStatus;
    
    @Column(name = "purchase_date")
    private LocalDate purchaseDate;
    
    @Column(name = "last_service_date")
    private LocalDate lastServiceDate;

    @Column(name = "next_service_date")
    private LocalDate nextServiceDate;


    @Column(name = "remarks", length = 500)
    private String remarks;
}