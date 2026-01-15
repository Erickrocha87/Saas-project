package com.saas.rocha.service;

import com.saas.rocha.entity.ApiProduct;
import com.saas.rocha.entity.Tenant;
import com.saas.rocha.enums.Status;
import com.saas.rocha.repository.ApiProductReposioty;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApiProductService {

    private final ApiProductReposioty apiProductReposioty;

    public ApiProduct create(ApiProduct apiProduct) {
        return apiProductReposioty.save(apiProduct);
    }

    public void delete(Long id) {
        ApiProduct apiProduct = apiProductReposioty.getReferenceById(id);
        apiProductReposioty.delete(apiProduct);
    }

    public ApiProduct findById(Long id) {
        return apiProductReposioty.findById(id)
                .orElseThrow(() -> new RuntimeException("ApiProduct not found"));
    }

    public List<ApiProduct> findAll() {
        return apiProductReposioty.findAll();
    }

    public void updateStatus(Long id, Status statud) {
       ApiProduct apiProduct = apiProductReposioty.getReferenceById(id);
       apiProduct.setStatus(statud);
    }
}
