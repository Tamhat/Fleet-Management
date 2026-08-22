package com.fleet.management.controller;

import com.fleet.management.entity.ServiceHistory;
import com.fleet.management.repository.ServiceHistoryRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/service-historys")
@RequiredArgsConstructor
public class ServiceHistoryController {

    private final ServiceHistoryRepository serviceHistoryRepository;

    @GetMapping
    public ResponseEntity<List<ServiceHistory>> getAll() {
        return ResponseEntity.ok(serviceHistoryRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceHistory> getById(@PathVariable Long id) {
        return serviceHistoryRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ServiceHistory> create(@Valid @RequestBody ServiceHistory entity) {
        ServiceHistory savedEntity = serviceHistoryRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceHistory> update(@PathVariable Long id, @Valid @RequestBody ServiceHistory entity) {
        if (!serviceHistoryRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        ServiceHistory updatedEntity = serviceHistoryRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!serviceHistoryRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        serviceHistoryRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
