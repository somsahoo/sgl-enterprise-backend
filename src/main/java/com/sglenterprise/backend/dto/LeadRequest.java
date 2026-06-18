package com.sglenterprise.backend.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadRequest {

    @NotBlank(message = "Full name is required")
    @Size(min = 2, max = 80, message = "Name must be between 2 and 80 characters")
    private String name;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[+0-9\\s-]{7,15}$", message = "Enter a valid phone number")
    private String phone;

    @Email(message = "Invalid email address")
    @Size(max = 120)
    private String email;

    @NotBlank(message = "Address is required")
    @Size(min = 3, max = 200, message = "Address must be between 3 and 200 characters")
    private String address;

    @NotBlank(message = "Requirements are required")
    @Size(min = 5, max = 800, message = "Tell us briefly about your requirement")
    private String requirement;
}
