package com.sglenterprise.backend.service;

import com.sglenterprise.backend.dto.LeadRequest;
import com.sglenterprise.backend.dto.LeadResponse;
import com.sglenterprise.backend.entity.Lead;
import com.sglenterprise.backend.entity.LeadStatus;
import com.sglenterprise.backend.exception.ResourceNotFoundException;
import com.sglenterprise.backend.repository.LeadRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LeadService {

    private final LeadRepository leadRepository;

    @Transactional
    public LeadResponse submitLead(LeadRequest request) {
        Lead lead = Lead.builder()
                .fullName(request.getName())
                .phoneNumber(request.getPhone())
                .email(request.getEmail())
                .address(request.getAddress())
                .requirements(request.getRequirement())
                .status(LeadStatus.NEW)
                .build();

        Lead saved = leadRepository.save(lead);
        return mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<LeadResponse> getAllLeads(Pageable pageable) {
        return leadRepository.findAllByOrderByCreatedAtDesc(pageable)
                .map(this::mapToResponse);
    }

    @Transactional
    public LeadResponse updateLeadStatus(UUID id, LeadStatus status) {
        Lead lead = leadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead not found with ID: " + id));

        lead.setStatus(status);
        Lead updated = leadRepository.save(lead);
        return mapToResponse(updated);
    }

    private LeadResponse mapToResponse(Lead lead) {
        return LeadResponse.builder()
                .id(lead.getId())
                .fullName(lead.getFullName())
                .phoneNumber(lead.getPhoneNumber())
                .email(lead.getEmail())
                .address(lead.getAddress())
                .requirements(lead.getRequirements())
                .status(lead.getStatus())
                .createdAt(lead.getCreatedAt())
                .updatedAt(lead.getUpdatedAt())
                .build();
    }
}
