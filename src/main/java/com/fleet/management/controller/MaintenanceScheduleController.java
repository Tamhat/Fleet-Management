package com.fleet.management.controller;

import com.fleet.management.entity.MaintenanceSchedule;
import com.fleet.management.repository.MaintenanceScheduleRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/maintenance-schedules")
@RequiredArgsConstructor
public class MaintenanceScheduleController {

    private final MaintenanceScheduleRepository maintenanceScheduleRepository;

    @GetMapping
    public ResponseEntity<List<MaintenanceSchedule>> getAll() {
        return ResponseEntity.ok(maintenanceScheduleRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaintenanceSchedule> getById(@PathVariable Long id) {
        return maintenanceScheduleRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MaintenanceSchedule> create(@Valid @RequestBody MaintenanceSchedule entity) {
        MaintenanceSchedule savedEntity = maintenanceScheduleRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaintenanceSchedule> update(@PathVariable Long id, @Valid @RequestBody MaintenanceSchedule entity) {
        if (!maintenanceScheduleRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        MaintenanceSchedule updatedEntity = maintenanceScheduleRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!maintenanceScheduleRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        maintenanceScheduleRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
