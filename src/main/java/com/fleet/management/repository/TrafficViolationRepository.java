package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface TrafficViolationRepository {
    TrafficViolation save(TrafficViolation entity);
    Optional<TrafficViolation> findById(Long id);
    List<TrafficViolation> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
