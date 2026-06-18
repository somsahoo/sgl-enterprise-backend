package com.sglenterprise.backend.dto;

import com.sglenterprise.backend.entity.LeadStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeadStatusUpdateRequest {

    @NotNull(message = "Status is required")
    private LeadStatus status;
}
