package com.ngo.beneficiary.entity;



import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "education_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EducationDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "education_id")
    private Long educationId;

    @Column(name = "beneficiary_id", nullable = false)
    private Long beneficiaryId;

    @Column(name = "qualification")
    private String qualification;

    @Column(name = "institution_name")
    private String institutionName;

    @Column(name = "field_of_study")
    private String fieldOfStudy;

    @Column(name = "year_of_completion")
    private Integer yearOfCompletion;

    @Column(name = "currently_studying")
    private Boolean currentlyStudying;

    @Enumerated(EnumType.STRING)
    @Column(name = "education_status")
    private EducationStatus educationStatus;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (currentlyStudying == null) {
            currentlyStudying = false;
        }

        if (educationStatus == null) {
            educationStatus = EducationStatus.NOT_ENROLLED;
        }
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
