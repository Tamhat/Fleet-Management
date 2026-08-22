package com.fleet.management.controller;

import com.fleet.management.entity.ComplianceDocument;
import com.fleet.management.repository.ComplianceDocumentRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/compliance-documents")
@RequiredArgsConstructor
public class ComplianceDocumentController {

    private final ComplianceDocumentRepository complianceDocumentRepository;

    @GetMapping
    public ResponseEntity<List<ComplianceDocument>> getAll() {
        return ResponseEntity.ok(complianceDocumentRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComplianceDocument> getById(@PathVariable Long id) {
        return complianceDocumentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ComplianceDocument> create(@Valid @RequestBody ComplianceDocument entity) {
        ComplianceDocument savedEntity = complianceDocumentRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ComplianceDocument> update(@PathVariable Long id, @Valid @RequestBody ComplianceDocument entity) {
        if (!complianceDocumentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        ComplianceDocument updatedEntity = complianceDocumentRepository.save(entity);
        return ResponseEntity.ok(updatedEntity);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!complianceDocumentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        complianceDocumentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
