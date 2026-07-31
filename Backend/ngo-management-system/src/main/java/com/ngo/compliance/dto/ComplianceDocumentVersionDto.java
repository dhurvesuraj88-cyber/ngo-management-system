package com.ngo.compliance.dto;

import com.ngo.compliance.entity.enums.VersionStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceDocumentVersionDto {
    private Long versionId;

    @NotNull(message = "compliance id is required")
    private Long complianceId;

    private Integer versionNumber;

    @NotBlank(message = "file name is required")
    private String fileName;

    @NotBlank(message = "file path is required")
    private String filePath;

    private String uploadedBy;
    private LocalDateTime uploadedDate;
    private String remarks;
    private VersionStatus status;
}
