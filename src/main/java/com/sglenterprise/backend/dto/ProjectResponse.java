package com.sglenterprise.backend.dto;

import com.sglenterprise.backend.entity.ProjectCategory;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectResponse {
    private Long id;
    private String title;
    private ProjectCategory category;
    private String location;
    private String capacity;
    private String imageUrl;
    private String description;
}
