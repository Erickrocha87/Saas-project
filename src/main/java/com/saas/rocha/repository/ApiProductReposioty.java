package com.saas.rocha.repository;

import com.saas.rocha.entity.ApiProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApiProductReposioty extends JpaRepository<ApiProduct, Long> {
}
