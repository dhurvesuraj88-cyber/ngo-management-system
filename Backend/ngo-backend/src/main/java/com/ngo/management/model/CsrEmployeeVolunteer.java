package com.ngo.management.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "csr_employee_volunteering_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CsrEmployeeVolunteer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String driveName;
    private String corporatePartner;
    private Integer volunteerCount;
    private Integer totalHours;
    private String activityType; // Teaching, Plantation Drive, Medical Camp, Tech Mentorship
    private String location;
    private LocalDate driveDate;
    private String status; // Completed, Upcoming, In Progress
}
