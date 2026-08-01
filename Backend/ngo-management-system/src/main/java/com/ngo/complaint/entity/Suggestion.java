package com.ngo.complaint.entity;

import java.time.LocalDateTime;

import com.ngo.complaint.enums.SuggestionCategory;
import com.ngo.complaint.enums.SuggestionStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
    name = "account_suggestions_box",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_suggestion_code", columnNames = "suggestion_code")
    },
    indexes = {
        @Index(name = "idx_sug_category", columnList = "category"),
        @Index(name = "idx_sug_status", columnList = "status")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Suggestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "suggestion_id")
    private Long id;

    @NotBlank(message = "Suggestion code is required")
    @Column(name = "suggestion_code", nullable = false, length = 50)
    private String suggestionCode;

    @NotBlank(message = "Title is required")
    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "submitter_name", length = 150)
    private String submitterName;

    @Column(name = "submitter_email", length = 150)
    private String submitterEmail;

    @Column(name = "is_anonymous", nullable = false)
    private Boolean isAnonymous;

    @NotNull(message = "Category is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "category", nullable = false, length = 40)
    private SuggestionCategory category;

    @NotBlank(message = "Description is required")
    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "impact_assessment", columnDefinition = "TEXT")
    private String impactAssessment;

    @Column(name = "upvotes", nullable = false)
    private Integer upvotes;

    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private SuggestionStatus status;

    @Column(name = "committee_response", columnDefinition = "TEXT")
    private String committeeResponse;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDateTime updatedDate;

    @PrePersist
    public void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
        if (this.isAnonymous == null) this.isAnonymous = false;
        if (this.upvotes == null) this.upvotes = 0;
        if (this.status == null) this.status = SuggestionStatus.SUBMITTED;
        if (this.isAnonymous) {
            this.submitterName = "Anonymous Submitter";
            this.submitterEmail = "N/A";
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}
