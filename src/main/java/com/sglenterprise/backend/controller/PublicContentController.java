package com.sglenterprise.backend.controller;

import com.sglenterprise.backend.dto.ProjectResponse;
import com.sglenterprise.backend.dto.ServiceResponse;
import com.sglenterprise.backend.service.ProjectService;
import com.sglenterprise.backend.service.ServiceItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class PublicContentController {

    private final ProjectService projectService;
    private final ServiceItemService serviceService;

    @GetMapping("/services")
    public ResponseEntity<List<ServiceResponse>> getServices() {
        return ResponseEntity.ok(serviceService.getAllServices());
    }

    @GetMapping("/projects")
    public ResponseEntity<List<ProjectResponse>> getProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }
}
