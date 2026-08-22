package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface ComplianceDocumentRepository {
    ComplianceDocument save(ComplianceDocument entity);
    Optional<ComplianceDocument> findById(Long id);
    List<ComplianceDocument> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
