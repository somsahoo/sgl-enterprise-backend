package com.sglenterprise.backend.service;

import com.sglenterprise.backend.dto.ServiceResponse;
import com.sglenterprise.backend.entity.ServiceItem;
import com.sglenterprise.backend.repository.ServiceItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceItemService {

    private final ServiceItemRepository serviceItemRepository;

    @Transactional(readOnly = true)
    public List<ServiceResponse> getAllServices() {
        return serviceItemRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ServiceResponse mapToResponse(ServiceItem service) {
        return ServiceResponse.builder()
                .id(service.getId())
                .title(service.getTitle())
                .description(service.getDescription())
                .iconName(service.getIconName())
                .build();
    }
}
