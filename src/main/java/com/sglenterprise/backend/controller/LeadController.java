package com.sglenterprise.backend.controller;

import com.sglenterprise.backend.dto.LeadRequest;
import com.sglenterprise.backend.dto.LeadResponse;
import com.sglenterprise.backend.service.LeadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/leads")
@RequiredArgsConstructor
public class LeadController {

    private final LeadService leadService;

    @PostMapping
    public ResponseEntity<LeadResponse> submitLead(@Valid @RequestBody LeadRequest request) {
        LeadResponse response = leadService.submitLead(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
