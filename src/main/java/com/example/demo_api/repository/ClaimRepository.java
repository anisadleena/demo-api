package com.example.demo_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo_api.model.Claim;

public interface ClaimRepository extends JpaRepository<Claim, String> {

}
