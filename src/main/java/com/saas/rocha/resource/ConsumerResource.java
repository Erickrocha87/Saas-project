package com.saas.rocha.resource;

import com.saas.rocha.entity.Consumer;
import com.saas.rocha.enums.Status;
import com.saas.rocha.service.ConsumerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/consumer")
@RequiredArgsConstructor
public class ConsumerResource {

    private final ConsumerService consumerService;

    @PostMapping
    public ResponseEntity<Consumer> create(Consumer consumer) {
        return ResponseEntity.status(HttpStatus.CREATED).body(consumerService.create(consumer));
    }

    @GetMapping
    public ResponseEntity<List<Consumer>> getAll() {
        return ResponseEntity.ok().body(consumerService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Consumer> getById(@PathVariable Long id) {
        return ResponseEntity.ok().body(consumerService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Consumer> update(@PathVariable Long id, @RequestBody Status status) {
        return ResponseEntity.ok().body(consumerService.updateStatus(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Consumer> delete(@PathVariable Long id) {
        consumerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
