package com.ngo.asset.entity;

import java.time.LocalDateTime;

import com.ngo.asset.enums.Status;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "asset_category_master")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssetCategoryMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;


    @Column(nullable = false, unique = true, length = 100)
    private String categoryName;


    @Column(columnDefinition = "TEXT")
    private String description;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.ACTIVE;


    @Column(length = 100, updatable = false)
    private String createdBy;


    @Column(updatable = false)
    private LocalDateTime createdDate;


    @Column(length = 100)
    private String updatedBy;


    private LocalDateTime updatedDate;


    @PrePersist
    public void prePersist() {
        this.createdDate = LocalDateTime.now();

        if(this.status == null){
            this.status = Status.ACTIVE;
        }
    }


    @PreUpdate
    public void preUpdate() {
        this.updatedDate = LocalDateTime.now();
    }

}