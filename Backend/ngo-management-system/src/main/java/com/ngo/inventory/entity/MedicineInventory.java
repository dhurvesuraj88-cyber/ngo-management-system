package com.ngo.inventory.entity;

import java.time.LocalDate;



import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "medicine_inventory_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicineInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "medicine_id")
    private Long medicineId;

    @NotNull(message = "Inventory is required")
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_id", nullable = false, unique = true)
    private InventoryMaster inventory;

    @NotBlank(message = "Medicine name is required")
    @Column(name = "medicine_name", nullable = false, length = 200)
    private String medicineName;


    @NotBlank(message = "Batch number is required")
    @Column(name = "batch_number", nullable = false, length = 100)
    private String batchNumber;

    @NotBlank(message = "Manufacturer is required")
    @Column(name = "manufacturer", nullable = false, length = 200)
    private String manufacturer;

    @NotNull(message = "Manufacturing date is required")
    @Column(name = "manufacturing_date", nullable = false)
    private LocalDate manufacturingDate;

    @NotNull(message = "Expiry date is required")
    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiryDate;

    @Column(name = "dosage", length = 50)
    private String dosage;

    @Column(name = "storage_temperature", length = 50)
    private String storageTemperature;
}

   