package com.fleet.management.controller;

import com.fleet.management.entity.VehicleInspection;
import com.fleet.management.repository.VehicleInspectionRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicle-inspections")
@RequiredArgsConstructor
public class VehicleInspectionController {

    private final VehicleInspectionRepository vehicleInspectionRepository;

    @GetMapping
    public ResponseEntity<List<VehicleInspection>> getAll() {
        return ResponseEntity.ok(vehicleInspectionRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehicleInspection> getById(@PathVariable Long id) {
        return vehicleInspectionRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<VehicleInspection> create(@Valid @RequestBody VehicleInspection entity) {
        VehicleInspection savedEntity = vehicleInspectionRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehicleInspection> update(@PathVariable Long id, @Valid @RequestBody VehicleInspection entity) {
        if (!vehicleInspectionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        VehicleInspection updatedEntity = vehicleInspectionRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!vehicleInspectionRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        vehicleInspectionRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
