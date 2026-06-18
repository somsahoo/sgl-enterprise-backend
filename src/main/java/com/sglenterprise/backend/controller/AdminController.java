package com.sglenterprise.backend.controller;

import com.sglenterprise.backend.dto.*;
import com.sglenterprise.backend.entity.AdminUser;
import com.sglenterprise.backend.repository.AdminUserRepository;
import com.sglenterprise.backend.security.JwtService;
import com.sglenterprise.backend.service.LeadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminUserRepository adminUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final LeadService leadService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        AdminUser admin = adminUserRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), admin.getPasswordHash())) {
            throw new BadCredentialsException("Invalid username or password");
        }

        String token = jwtService.generateToken(admin.getUsername());
        AuthResponse response = AuthResponse.builder()
                .token(token)
                .expiresIn(jwtService.getExpirationMs())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/leads")
    public ResponseEntity<Page<LeadResponse>> getLeads(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "15") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<LeadResponse> leads = leadService.getAllLeads(pageable);
        return ResponseEntity.ok(leads);
    }

    @PutMapping("/leads/{id}")
    public ResponseEntity<LeadResponse> updateLeadStatus(
            @PathVariable UUID id,
            @Valid @RequestBody LeadStatusUpdateRequest request
    ) {
        LeadResponse response = leadService.updateLeadStatus(id, request.getStatus());
        return ResponseEntity.ok(response);
    }
}
