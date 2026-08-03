package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "documents_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String category; // Agreements, Certification, Images, Videos, Project Documents, Policies, Audit Files
    private String fileType; // PDF, MP4, JPG, PNG, DOCX, XLSX
    private String fileSize; // e.g. 2.4 MB, 15.8 MB
    private String relatedEntity; // Project Name, Donor Name, Compliance Body
    private LocalDate uploadDate;
    private String uploadedBy;
    private String fileUrl;
    private String status; // Active, Archived, Under Review
}
