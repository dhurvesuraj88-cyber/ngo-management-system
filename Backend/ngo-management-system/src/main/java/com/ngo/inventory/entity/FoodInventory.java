package com.ngo.inventory.entity;

import java.time.LocalDate;

import com.ngo.inventory.enums.FoodType;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "food_Inventory_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "food_id")
    private Long foodId;

    @NotNull(message = "Inventory is required")
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_id", nullable = false, unique = true)
    private InventoryMaster inventory;

    @NotNull(message = "Food type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "food_type", length = 50)
    private FoodType  foodType;


    @Column(name = "batch_number", length = 100)
    private String batchNumber;

    @Column(name = "manufacture_date")
    private LocalDate manufactureDate;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "storage_temperature", length = 50)
    private String storageTemperature;

    @Column(name = "storage_location", length = 100)
    private String storageLocation;

    @Column(name = "remarks", length = 500)
    private String remarks;
 
}