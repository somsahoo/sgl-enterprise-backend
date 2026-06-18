package com.sglenterprise.backend.service;

import com.sglenterprise.backend.dto.ProjectResponse;
import com.sglenterprise.backend.entity.ProjectPortfolio;
import com.sglenterprise.backend.repository.ProjectPortfolioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectPortfolioRepository projectRepository;

    @Transactional(readOnly = true)
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ProjectResponse mapToResponse(ProjectPortfolio project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .title(project.getTitle())
                .category(project.getCategory())
                .location(project.getLocation())
                .capacity(project.getCapacity())
                .imageUrl(project.getImageUrl())
                .description(project.getDescription())
                .build();
    }
}
