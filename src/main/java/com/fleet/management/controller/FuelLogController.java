package com.fleet.management.controller;

import com.fleet.management.entity.FuelLog;
import com.fleet.management.repository.FuelLogRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/fuel-logs")
@RequiredArgsConstructor
public class FuelLogController {

    private final FuelLogRepository fuelLogRepository;

    @GetMapping
    public ResponseEntity<List<FuelLog>> getAll() {
        return ResponseEntity.ok(fuelLogRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuelLog> getById(@PathVariable Long id) {
        return fuelLogRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<FuelLog> create(@Valid @RequestBody FuelLog entity) {
        FuelLog savedEntity = fuelLogRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuelLog> update(@PathVariable Long id, @Valid @RequestBody FuelLog entity) {
        if (!fuelLogRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        FuelLog updatedEntity = fuelLogRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!fuelLogRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        fuelLogRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
