package com.example.demo_api.model;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;

@Entity
public class Claim {

    @Id
    private String id = UUID.randomUUID().toString();

    private String policyNumber;
    private Double claimAmount;
    private Date submissionDate;
    
    @Enumerated(EnumType.STRING)
    private ClaimStatus status;

    // setter and getter methods
    public Claim() {
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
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

    @Override
    public String toString() {
        return "Claim{" +
                "id='" + id + '\'' +
                ", policyNumber='" + policyNumber + '\'' +
                ", claimAmount=" + claimAmount +
                ", submissionDate=" + submissionDate +
                ", status=" + status +
                '}';
    }
}
