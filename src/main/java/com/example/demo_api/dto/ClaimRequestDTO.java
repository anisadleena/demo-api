package com.example.demo_api.dto;

import java.util.Date;

import com.example.demo_api.model.ClaimStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class ClaimRequestDTO {
    private String policyNumber;
    private Double claimAmount;
    private Date submissionDate;

    @Enumerated(EnumType.STRING)
    private ClaimStatus status;

    // setter and getter methods
    public ClaimRequestDTO() {
    }

    public Double getClaimAmount() {
        return claimAmount;
    }

    public void setClaimAmount(Double claimAmount) {
        this.claimAmount = claimAmount;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public Date getSubmissionDate() {
        return submissionDate;
    }

    public void setSubmissionDate(Date submissionDate) {
        this.submissionDate = submissionDate;
    }

    public ClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ClaimStatus status) {
        this.status = status;
    }
}
