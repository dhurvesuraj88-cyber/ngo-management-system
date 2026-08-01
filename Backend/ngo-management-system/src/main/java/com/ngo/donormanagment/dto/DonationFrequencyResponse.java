package com.ngo.donormanagment.dto;
 

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class DonationFrequencyResponse {

    private Long frequencyId;

    private Long donorId;

    public Long getFrequencyId() {
		return frequencyId;
	}

	public void setFrequencyId(Long frequencyId) {
		this.frequencyId = frequencyId;
	}

	public Long getDonorId() {
		return donorId;
	}

	public void setDonorId(Long donorId) {
		this.donorId = donorId;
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

	private String frequencyType;

    private LocalDate nextDonationDate;

    private String reminderStatus;

    private LocalDateTime createdAt;

}