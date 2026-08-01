package com.ngo.donormanagment.dto;

 

import lombok.Data;

@Data
public class DonorSegmentationRequest {

    public Long getDonorId() {
		return donorId;
	}

	public void setDonorId(Long donorId) {
		this.donorId = donorId;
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

	private Long donorId;

    private String segmentName;

    private String criteria;

}
