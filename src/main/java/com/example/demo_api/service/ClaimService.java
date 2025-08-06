package com.example.demo_api.service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo_api.dto.ClaimRequestDTO;
import com.example.demo_api.dto.ClaimResponseDTO;
import com.example.demo_api.model.Claim;
import com.example.demo_api.model.ClaimStatus;
import com.example.demo_api.repository.ClaimRepository;

@Service
public class ClaimService {
    
    @Autowired
    private ClaimRepository claimRepository;

    public ClaimResponseDTO createClaim(ClaimRequestDTO claimRequestDTO) {
        Claim claim = new Claim();
        claim.setClaimAmount(claimRequestDTO.getClaimAmount());
        claim.setPolicyNumber(claimRequestDTO.getPolicyNumber());
        claim.setSubmissionDate(Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        claim.setStatus(ClaimStatus.PENDING);

        System.out.println("Creating claim: " + claim);
        
        Claim savedClaim = claimRepository.save(claim);

        ClaimResponseDTO responseDTO = new ClaimResponseDTO();
        responseDTO.setPolicyNumber(savedClaim.getPolicyNumber());
        responseDTO.setClaimAmount(savedClaim.getClaimAmount());
        responseDTO.setSubmissionDate(savedClaim.getSubmissionDate());
        responseDTO.setStatus(savedClaim.getStatus());
        
        return responseDTO;
    }

    public ClaimResponseDTO getClaimById(String id) {
        Claim claim = claimRepository.findById(id).orElse(null);
        if (claim == null) {
            return null;
        }
        
        ClaimResponseDTO responseDTO = new ClaimResponseDTO();
        responseDTO.setPolicyNumber(claim.getPolicyNumber());
        responseDTO.setClaimAmount(claim.getClaimAmount());
        responseDTO.setSubmissionDate(claim.getSubmissionDate());
        responseDTO.setStatus(claim.getStatus());
        
        return responseDTO;
    }
}
