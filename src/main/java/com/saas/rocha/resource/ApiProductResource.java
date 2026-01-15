package com.saas.rocha.resource;

import com.saas.rocha.entity.ApiProduct;
import com.saas.rocha.entity.Tenant;
import com.saas.rocha.enums.Status;
import com.saas.rocha.service.ApiProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/api-product")
@RequiredArgsConstructor
public class ApiProductResource {

    private final ApiProductService apiProductService;

    @PostMapping
    public ResponseEntity<ApiProduct> create(@RequestBody ApiProduct apiProduct) {
        return ResponseEntity.status(HttpStatus.CREATED).body(apiProductService.create(apiProduct));
    }

    @GetMapping
    public ResponseEntity<List<ApiProduct>> findAll() {
        return ResponseEntity.ok().body(apiProductService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiProduct> findApiProduct(@PathVariable Long id) {
        return ResponseEntity.ok().body(apiProductService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiProduct> deleteApiProduct(@PathVariable Long id) {
        apiProductService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStatus(@PathVariable Long id, @RequestBody Status status) {
        apiProductService.updateStatus(id, status);
        return ResponseEntity.ok().body("Status atulizado com sucesso");
    }
}
