package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface FleetGroupRepository {
    FleetGroup save(FleetGroup entity);
    Optional<FleetGroup> findById(Long id);
    List<FleetGroup> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
