package com.saas.rocha.service;

import com.saas.rocha.entity.Consumer;
import com.saas.rocha.enums.Status;
import com.saas.rocha.repository.ConsumerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsumerService {

    private final ConsumerRepository consumerRepository;

    public Consumer create(Consumer consumer) {
        return consumerRepository.save(consumer);
    }

    public Consumer findById(Long id) {
        return consumerRepository.findById(id).orElseThrow(() -> new RuntimeException("Consumer not found"));
    }

    public List<Consumer> findAll() {
        return consumerRepository.findAll();
    }

    public Consumer updateStatus(Long id, Status status) {
        Consumer consumer = consumerRepository.getReferenceById(id);
        consumer.setStatus(status);
        return consumerRepository.save(consumer);
    }

    public void deleteById(Long id) {
        Consumer consumer = consumerRepository.getReferenceById(id);
        consumerRepository.delete(consumer);
    }
}
