package com.ngo.donormanagment.entity;

import java.time.LocalDateTime;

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
@Table(name="donor_segmentation")
@Getter
@Setter
public class DonorSegmentation {


@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long segmentId;



@ManyToOne
@JoinColumn(name="donor_id")
private IndividualDonor donor;



private String segmentName;


public Long getSegmentId() {
	return segmentId;
}


public void setSegmentId(Long segmentId) {
	this.segmentId = segmentId;
}


public IndividualDonor getDonor() {
	return donor;
}


public void setDonor(IndividualDonor donor) {
	this.donor = donor;
}


public String getSegmentName() {
	return segmentName;
}


public void setSegmentName(String segmentName) {
	this.segmentName = segmentName;
}


public String getCriteria() {
	return criteria;
}


public void setCriteria(String criteria) {
	this.criteria = criteria;
}


public LocalDateTime getCreatedAt() {
	return createdAt;
}


public void setCreatedAt(LocalDateTime createdAt) {
	this.createdAt = createdAt;
}


private String criteria;


private LocalDateTime createdAt;


}