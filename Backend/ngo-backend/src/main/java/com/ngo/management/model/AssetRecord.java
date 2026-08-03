package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "assets_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssetRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String assetTag; // AST-1001, AST-1002
    private String assetName;
    private String category; // Computers, Vehicles, Furniture, Office Equipment
    private String serialNumber; // S/N or Vehicle Reg No
    private String location; // HQ Delhi, Jaipur Centre, Lucknow Office
    private String assignedTo; // Staff Name or Department
    private LocalDate purchaseDate;
    private Double purchasePrice;
    private Double currentValuation;
    private Double depreciationRate; // e.g. 15.0 (%)
    private String depreciationMethod; // Straight Line, Declining Balance
    private LocalDate lastMaintenanceDate;
    private LocalDate nextMaintenanceDate;
    private String maintenanceVendor;
    private Double maintenanceCost;
    private String conditionStatus; // Excellent, Good, Needs Repair, Retired
    private String status; // Active, In Maintenance, Scrapped, Disposed
}
