package com.sglenterprise.backend.dto;

import com.sglenterprise.backend.entity.LeadStatus;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadResponse {

    private UUID id;
    private String fullName;
    private String phoneNumber;
    private String email;
    private String address;
    private String requirements;
    private LeadStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
