package com.fleet.management.controller;

import com.fleet.management.entity.DriverLicense;
import com.fleet.management.repository.DriverLicenseRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/driver-licenses")
@RequiredArgsConstructor
public class DriverLicenseController {

    private final DriverLicenseRepository driverLicenseRepository;

    @GetMapping
    public ResponseEntity<List<DriverLicense>> getAll() {
        return ResponseEntity.ok(driverLicenseRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DriverLicense> getById(@PathVariable Long id) {
        return driverLicenseRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DriverLicense> create(@Valid @RequestBody DriverLicense entity) {
        DriverLicense savedEntity = driverLicenseRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DriverLicense> update(@PathVariable Long id, @Valid @RequestBody DriverLicense entity) {
        if (!driverLicenseRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        DriverLicense updatedEntity = driverLicenseRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!driverLicenseRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        driverLicenseRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
