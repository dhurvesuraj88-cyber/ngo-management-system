package com.ngo.donormanagment.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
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
@Table(name="donor_history")
@Getter
@Setter
public class DonorHistory {

	 
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long historyId;


@ManyToOne
@JoinColumn(name="donor_id")
private IndividualDonor donor;


private LocalDate donationDate;


private BigDecimal amount;


private String campaign;


private String paymentMode;


@Column(unique=true)
private String receiptNo;


private String remarks;


public Long getHistoryId() {
	return historyId;
}


public void setHistoryId(Long historyId) {
	this.historyId = historyId;
}


public IndividualDonor getDonor() {
	return donor;
}


public void setDonor(IndividualDonor donor) {
	this.donor = donor;
}


public LocalDate getDonationDate() {
	return donationDate;
}


public void setDonationDate(LocalDate donationDate) {
	this.donationDate = donationDate;
}


public BigDecimal getAmount() {
	return amount;
}


public void setAmount(BigDecimal amount) {
	this.amount = amount;
}


public String getCampaign() {
	return campaign;
}


public void setCampaign(String campaign) {
	this.campaign = campaign;
}


public String getPaymentMode() {
	return paymentMode;
}


public void setPaymentMode(String paymentMode) {
	this.paymentMode = paymentMode;
}


public String getReceiptNo() {
	return receiptNo;
}


public void setReceiptNo(String receiptNo) {
	this.receiptNo = receiptNo;
}


public String getRemarks() {
	return remarks;
}


public void setRemarks(String remarks) {
	this.remarks = remarks;
}


public LocalDateTime getCreatedAt() {
	return createdAt;
}


public void setCreatedAt(LocalDateTime createdAt) {
	this.createdAt = createdAt;
}


private LocalDateTime createdAt;


}