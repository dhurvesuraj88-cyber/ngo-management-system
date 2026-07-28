package com.ngo.donormanagment.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class IndividualDonorRequest {


private String firstName;

private String lastName;

private String email;

private String mobile;

private LocalDate dateOfBirth;

private String address;

public String getFirstName() {
	return firstName;
}

public void setFirstName(String firstName) {
	this.firstName = firstName;
}

public String getLastName() {
	return lastName;
}

public void setLastName(String lastName) {
	this.lastName = lastName;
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

public LocalDate getDateOfBirth() {
	return dateOfBirth;
}

public void setDateOfBirth(LocalDate dateOfBirth) {
	this.dateOfBirth = dateOfBirth;
}

public String getAddress() {
	return address;
}

public void setAddress(String address) {
	this.address = address;
}

public String getOccupation() {
	return occupation;
}

public void setOccupation(String occupation) {
	this.occupation = occupation;
}

public String getPreferredCommunication() {
	return preferredCommunication;
}

public void setPreferredCommunication(String preferredCommunication) {
	this.preferredCommunication = preferredCommunication;
}

private String occupation;

private String preferredCommunication;


}