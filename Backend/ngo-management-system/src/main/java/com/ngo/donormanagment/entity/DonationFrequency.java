package com.ngo.donormanagment.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "donation_frequency")
@Data
public class DonationFrequency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long frequencyId;

    @ManyToOne
    @JoinColumn(name = "donor_id")
    private IndividualDonor donor;

    private String frequencyType;

    public Long getFrequencyId() {
		return frequencyId;
	}

	public void setFrequencyId(Long frequencyId) {
		this.frequencyId = frequencyId;
	}

	public IndividualDonor getDonor() {
		return donor;
	}

	public void setDonor(IndividualDonor donor) {
		this.donor = donor;
	}

	public String getFrequencyType() {
		return frequencyType;
	}

	public void setFrequencyType(String frequencyType) {
		this.frequencyType = frequencyType;
	}

	public LocalDate getNextDonationDate() {
		return nextDonationDate;
	}

	public void setNextDonationDate(LocalDate nextDonationDate) {
		this.nextDonationDate = nextDonationDate;
	}

	public String getReminderStatus() {
		return reminderStatus;
	}

	public void setReminderStatus(String reminderStatus) {
		this.reminderStatus = reminderStatus;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	private LocalDate nextDonationDate;

    private String reminderStatus;

    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();

        if (reminderStatus == null) {
            reminderStatus = "PENDING";
        }
    }
}