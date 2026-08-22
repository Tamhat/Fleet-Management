package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface TripAssignmentRepository {
    TripAssignment save(TripAssignment entity);
    Optional<TripAssignment> findById(Long id);
    List<TripAssignment> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
