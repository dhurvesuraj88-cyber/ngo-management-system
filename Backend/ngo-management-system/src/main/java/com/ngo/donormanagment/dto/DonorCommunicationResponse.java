package com.ngo.donormanagment.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class DonorCommunicationResponse {

    private Long communicationId;

    private Long donorId;

    public Long getCommunicationId() {
		return communicationId;
	}

	public void setCommunicationId(Long communicationId) {
		this.communicationId = communicationId;
	}

	public Long getDonorId() {
		return donorId;
	}

	public void setDonorId(Long donorId) {
		this.donorId = donorId;
	}

	public String getCommunicationType() {
		return communicationType;
	}

	public void setCommunicationType(String communicationType) {
		this.communicationType = communicationType;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public LocalDateTime getCommunicationDate() {
		return communicationDate;
	}

	public void setCommunicationDate(LocalDateTime communicationDate) {
		this.communicationDate = communicationDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	private String communicationType;

    private String subject;

    private String message;

    private LocalDateTime communicationDate;

    private String status;

}