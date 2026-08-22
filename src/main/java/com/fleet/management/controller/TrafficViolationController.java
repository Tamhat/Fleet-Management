package com.fleet.management.controller;

import com.fleet.management.entity.TrafficViolation;
import com.fleet.management.repository.TrafficViolationRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/traffic-violations")
@RequiredArgsConstructor
public class TrafficViolationController {

    private final TrafficViolationRepository trafficViolationRepository;

    @GetMapping
    public ResponseEntity<List<TrafficViolation>> getAll() {
        return ResponseEntity.ok(trafficViolationRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrafficViolation> getById(@PathVariable Long id) {
        return trafficViolationRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TrafficViolation> create(@Valid @RequestBody TrafficViolation entity) {
        TrafficViolation savedEntity = trafficViolationRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrafficViolation> update(@PathVariable Long id, @Valid @RequestBody TrafficViolation entity) {
        if (!trafficViolationRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        TrafficViolation updatedEntity = trafficViolationRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!trafficViolationRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        trafficViolationRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
