package com.ngo.donormanagment.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="corporate_donors")
@Getter
@Setter
public class CorporateDonor {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long donorId;


private String companyName;


private String contactPerson;


private String email;


private String mobile;


private String address;


private String industry;


private String preferredCommunication="Email";


private String status="ACTIVE";


private LocalDateTime createdAt;


public Long getDonorId() {
	return donorId;
}


public void setDonorId(Long donorId) {
	this.donorId = donorId;
}


public String getCompanyName() {
	return companyName;
}


public void setCompanyName(String companyName) {
	this.companyName = companyName;
}


public String getContactPerson() {
	return contactPerson;
}


public void setContactPerson(String contactPerson) {
	this.contactPerson = contactPerson;
}


public String getEmail() {
	return email;
}


public void setEmail(String email) {
	this.email = email;
}


public String getMobile() {
	return mobile;
}


public void setMobile(String mobile) {
	this.mobile = mobile;
}


public String getAddress() {
	return address;
}


public void setAddress(String address) {
	this.address = address;
}


public String getIndustry() {
	return industry;
}


public void setIndustry(String industry) {
	this.industry = industry;
}


public String getPreferredCommunication() {
	return preferredCommunication;
}


public void setPreferredCommunication(String preferredCommunication) {
	this.preferredCommunication = preferredCommunication;
}


public String getStatus() {
	return status;
}


public void setStatus(String status) {
	this.status = status;
}


public LocalDateTime getCreatedAt() {
	return createdAt;
}


public void setCreatedAt(LocalDateTime createdAt) {
	this.createdAt = createdAt;
}


public LocalDateTime getUpdatedAt() {
	return updatedAt;
}


public void setUpdatedAt(LocalDateTime updatedAt) {
	this.updatedAt = updatedAt;
}


private LocalDateTime updatedAt;


}