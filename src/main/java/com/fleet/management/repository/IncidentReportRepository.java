package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface IncidentReportRepository {
    IncidentReport save(IncidentReport entity);
    Optional<IncidentReport> findById(Long id);
    List<IncidentReport> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
