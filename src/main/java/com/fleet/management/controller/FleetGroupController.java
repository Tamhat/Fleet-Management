package com.fleet.management.controller;

import com.fleet.management.entity.FleetGroup;
import com.fleet.management.repository.FleetGroupRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/fleet-groups")
@RequiredArgsConstructor
public class FleetGroupController {

    private final FleetGroupRepository fleetGroupRepository;

    @GetMapping
    public ResponseEntity<List<FleetGroup>> getAll() {
        return ResponseEntity.ok(fleetGroupRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FleetGroup> getById(@PathVariable Long id) {
        return fleetGroupRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<FleetGroup> create(@Valid @RequestBody FleetGroup entity) {
        FleetGroup savedEntity = fleetGroupRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FleetGroup> update(@PathVariable Long id, @Valid @RequestBody FleetGroup entity) {
        if (!fleetGroupRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        FleetGroup updatedEntity = fleetGroupRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!fleetGroupRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        fleetGroupRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
