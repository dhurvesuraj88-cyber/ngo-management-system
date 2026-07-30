package com.ngo.inventory.entity;

import com.ngo.inventory.enums.GenderType;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clothes_inventory_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClothesInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "clothes_id")
    private Long clothesId;


    @NotNull(message = "Inventory is required")
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inventory_id", nullable = false, unique = true)
    private InventoryMaster inventory;

    @NotBlank(message = "Cloth type is required")
    @Column(name = "cloth_type", length = 100)
    private String clothType;


    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 20)
    private GenderType gender;


    @Column(name = "size", length = 20)
    private String size;


    @Column(name = "color", length = 50)
    private String color;


    @Column(name = "material", length = 100)
    private String material;
    
    @Column(name = "brand", length = 100)
    private String brand;

    @Column(name = "remarks", length = 500)
    private String remarks;

}