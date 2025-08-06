package com.example.demo_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_api.dto.ClaimRequestDTO;
import com.example.demo_api.dto.ClaimResponseDTO;
import com.example.demo_api.service.ClaimService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/demo-api/claims")
public class ClaimContoller {
    
    @Autowired
    private ClaimService claimService;

    @PostMapping("/create")
    public ClaimResponseDTO createClaim(@RequestBody ClaimRequestDTO claimRequestDTO) {
        return claimService.createClaim(claimRequestDTO);
    }

    @GetMapping("/get/{id}")
    public ClaimResponseDTO getClaimById(@PathVariable String id) {
        System.out.println("Fetching claim with ID: " + id);
        return claimService.getClaimById(id);
    }
    
}
