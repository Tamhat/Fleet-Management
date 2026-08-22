package com.fleet.management.controller;

import com.fleet.management.entity.FuelCard;
import com.fleet.management.repository.FuelCardRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/fuel-cards")
@RequiredArgsConstructor
public class FuelCardController {

    private final FuelCardRepository fuelCardRepository;

    @GetMapping
    public ResponseEntity<List<FuelCard>> getAll() {
        return ResponseEntity.ok(fuelCardRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuelCard> getById(@PathVariable Long id) {
        return fuelCardRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<FuelCard> create(@Valid @RequestBody FuelCard entity) {
        FuelCard savedEntity = fuelCardRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuelCard> update(@PathVariable Long id, @Valid @RequestBody FuelCard entity) {
        if (!fuelCardRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        FuelCard updatedEntity = fuelCardRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!fuelCardRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        fuelCardRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
