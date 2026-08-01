package com.ngo.donormanagment.dto;
 

import java.time.LocalDate;

import lombok.Data;

@Data
public class DonationFrequencyRequest {

    private Long donorId;

    private String frequencyType;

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

	private LocalDate nextDonationDate;

    private String reminderStatus;

}