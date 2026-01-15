package com.saas.rocha.service;

import com.saas.rocha.entity.Tenant;
import com.saas.rocha.enums.Status;
import com.saas.rocha.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TenantService {

    private final TenantRepository tenantRepository;

    public Tenant saveTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }

    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }

    public Tenant getById(Long id) {
        return tenantRepository.findById(id).orElseThrow(() -> new RuntimeException("Tenant not found"));
    }

    public void deleteTenant(Long id) {
        Tenant tenant = tenantRepository.getReferenceById(id);
        tenantRepository.delete(tenant);
    }

    public void updateTenantStatus (Long id, Status status) {
        Tenant tenant = tenantRepository.getReferenceById(id);
        tenant.setStatus(status);
        tenantRepository.save(tenant);
    }
}

