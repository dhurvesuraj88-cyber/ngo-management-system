package com.ngo.document.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.ngo.document.enums.Status;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
    name = "document_master",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_document_name",
            columnNames = "document_name"
        )
    },
    indexes = {
        @Index(name = "idx_document_category", columnList = "category_id"),
        @Index(name = "idx_document_status", columnList = "status"),
        @Index(name = "idx_document_uploaded_by", columnList = "uploaded_by")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DocumentMaster {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "document_id")
    private Integer documentId;

    @NotBlank(message = "Document name is required")
    @Column(name = "document_name", nullable = false, length = 255)
    private String documentName;

    @NotBlank(message = "File name is required")
    @Column(name = "file_name", nullable = false, length = 255)
    private String fileName;

    @NotBlank(message = "File path is required")
    @Column(name = "file_path", nullable = false, length = 500)
    private String filePath;

    @NotBlank(message = "File type is required")
    @Column(name = "file_type", nullable = false, length = 100)
    private String fileType;

    @NotNull(message = "File size is required")
    @Column(name = "file_size", nullable = false)
    private Long fileSize;

    @NotNull(message = "Document category is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    @JsonBackReference
    private DocumentCategory category;

    @Column(name = "uploaded_by", length = 100)
    private String uploadedBy;

    @Builder.Default
    @Column(name = "version_no", nullable = false)
    private Integer versionNo = 1;

    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    @Column(name = "remarks", length = 1000)
    private String remarks;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "status", nullable = false, length = 20)
    private Status status = Status.ACTIVE;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDateTime updatedDate;

    @Builder.Default
    @OneToMany(
            mappedBy = "document",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @JsonManagedReference
    private List<DocumentAccess> documentAccessList = new ArrayList<>();

    @Builder.Default
    @OneToMany(
            mappedBy = "document",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @JsonManagedReference
    private List<DocumentVersion> documentVersionList = new ArrayList<>();

    @PrePersist
    public void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();

        if (this.status == null) {
            this.status = Status.ACTIVE;
        }

        if (this.versionNo == null) {
            this.versionNo = 1;
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}