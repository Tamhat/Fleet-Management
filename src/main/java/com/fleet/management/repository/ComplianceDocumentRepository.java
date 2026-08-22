package com.fleet.management.repository;

import com.fleet.management.entity.ComplianceDocument;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComplianceDocumentRepository extends JpaRepository<ComplianceDocument, Long> {
}
