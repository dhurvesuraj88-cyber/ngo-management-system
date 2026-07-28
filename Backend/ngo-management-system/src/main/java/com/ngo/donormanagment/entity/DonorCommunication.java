package com.ngo.donormanagment.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="donor_communication")
@Getter
@Setter
public class DonorCommunication {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long communicationId;



@ManyToOne
@JoinColumn(name="donor_id")
private IndividualDonor donor;



private String communicationType;


private String subject;


@Column(columnDefinition="TEXT")
private String message;


public Long getCommunicationId() {
	return communicationId;
}


public void setCommunicationId(Long communicationId) {
	this.communicationId = communicationId;
}


public IndividualDonor getDonor() {
	return donor;
}


public void setDonor(IndividualDonor donor) {
	this.donor = donor;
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


private LocalDateTime communicationDate;


private String status="SENT";


}