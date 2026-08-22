package com.fleet.management.controller;

import com.fleet.management.entity.TripAssignment;
import com.fleet.management.repository.TripAssignmentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trip-assignments")
@RequiredArgsConstructor
public class TripAssignmentController {

    private final TripAssignmentRepository tripAssignmentRepository;

    @GetMapping
    public ResponseEntity<List<TripAssignment>> getAll() {
        return ResponseEntity.ok(tripAssignmentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TripAssignment> getById(@PathVariable Long id) {
        return tripAssignmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TripAssignment> create(@Valid @RequestBody TripAssignment entity) {
        TripAssignment savedEntity = tripAssignmentRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TripAssignment> update(@PathVariable Long id, @Valid @RequestBody TripAssignment entity) {
        if (!tripAssignmentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        TripAssignment updatedEntity = tripAssignmentRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!tripAssignmentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        tripAssignmentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
