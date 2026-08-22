package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface VehicleInspectionRepository {
    VehicleInspection save(VehicleInspection entity);
    Optional<VehicleInspection> findById(Long id);
    List<VehicleInspection> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
