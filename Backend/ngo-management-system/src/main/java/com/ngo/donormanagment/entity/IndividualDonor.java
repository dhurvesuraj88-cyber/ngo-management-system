package com.ngo.donormanagment.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table(name="individual_donors")
@AllArgsConstructor
@NoArgsConstructor
public class IndividualDonor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long donorId;


    @Column(nullable=false)
    private String firstName;


    public Long getDonorId() {
		return donorId;
	}


	public void setDonorId(Long donorId) {
		this.donorId = donorId;
	}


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


	@Column(nullable=false)
    private String lastName;


    @Column(unique=true,nullable=false)
    private String email;


    @Column(unique=true)
    private String mobile;


    private LocalDate dateOfBirth;


    @Column(columnDefinition="TEXT")
    private String address;


    private String occupation;


    private String preferredCommunication="Email";


    private String status="ACTIVE";


    private LocalDateTime createdAt;


    private LocalDateTime updatedAt;


    @PrePersist
    public void create(){

        createdAt=LocalDateTime.now();
        updatedAt=LocalDateTime.now();

    }


    @PreUpdate
    public void update(){

        updatedAt=LocalDateTime.now();

    }

}