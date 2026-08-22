package com.fleet.management.controller;

import com.fleet.management.entity.TelematicsEvent;
import com.fleet.management.repository.TelematicsEventRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/telematics-events")
@RequiredArgsConstructor
public class TelematicsEventController {

    private final TelematicsEventRepository telematicsEventRepository;

    @GetMapping
    public ResponseEntity<List<TelematicsEvent>> getAll() {
        return ResponseEntity.ok(telematicsEventRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TelematicsEvent> getById(@PathVariable Long id) {
        return telematicsEventRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TelematicsEvent> create(@Valid @RequestBody TelematicsEvent entity) {
        TelematicsEvent savedEntity = telematicsEventRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TelematicsEvent> update(@PathVariable Long id, @Valid @RequestBody TelematicsEvent entity) {
        if (!telematicsEventRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        TelematicsEvent updatedEntity = telematicsEventRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!telematicsEventRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        telematicsEventRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
