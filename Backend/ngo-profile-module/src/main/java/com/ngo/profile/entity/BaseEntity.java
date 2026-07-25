package com.ngo.profile.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Base entity providing a surrogate primary key, optimistic locking version,
 * and standard audit fields (created/modified by and at) for every entity
 * in the NGO Profile module.
 *
 * <p>All concrete entities must extend this class so that audit tracking
 * and identity semantics remain consistent across the module and so that
 * cross-cutting concerns (auditing) do not leak into business logic.</p>
 *
 * <p>Auditing is populated automatically via {@link AuditingEntityListener},
 * which is wired to the {@code AuditorAware} bean configured in
 * {@code com.ngo.profile.config.AuditingConfig}.</p>
 */
@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false, nullable = false)
    private Long id;

    /**
     * Optimistic locking token. Prevents lost updates when concurrent
     * transactions modify the same row.
     */
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @CreatedBy
    @Column(name = "created_by", updatable = false, length = 100)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "updated_by", length = 100)
    private String updatedBy;

    /**
     * Soft-delete flag. Records are never physically removed from
     * enterprise tables; this flag governs visibility instead.
     */
    @JsonIgnore
    @Column(name = "is_deleted", nullable = false)
    private boolean deleted = false;
}
