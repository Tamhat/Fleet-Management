package com.fleet.management.controller;

import com.fleet.management.entity.Geofence;
import com.fleet.management.repository.GeofenceRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/geofences")
@RequiredArgsConstructor
public class GeofenceController {

    private final GeofenceRepository geofenceRepository;

    @GetMapping
    public ResponseEntity<List<Geofence>> getAll() {
        return ResponseEntity.ok(geofenceRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Geofence> getById(@PathVariable Long id) {
        return geofenceRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Geofence> create(@Valid @RequestBody Geofence entity) {
        Geofence savedEntity = geofenceRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Geofence> update(@PathVariable Long id, @Valid @RequestBody Geofence entity) {
        if (!geofenceRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Geofence updatedEntity = geofenceRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!geofenceRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        geofenceRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
