package com.fleet.management.controller;

import com.fleet.management.entity.IncidentReport;
import com.fleet.management.repository.IncidentReportRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/incident-reports")
@RequiredArgsConstructor
public class IncidentReportController {

    private final IncidentReportRepository incidentReportRepository;

    @GetMapping
    public ResponseEntity<List<IncidentReport>> getAll() {
        return ResponseEntity.ok(incidentReportRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IncidentReport> getById(@PathVariable Long id) {
        return incidentReportRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<IncidentReport> create(@Valid @RequestBody IncidentReport entity) {
        IncidentReport savedEntity = incidentReportRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<IncidentReport> update(@PathVariable Long id, @Valid @RequestBody IncidentReport entity) {
        if (!incidentReportRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        IncidentReport updatedEntity = incidentReportRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!incidentReportRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        incidentReportRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
