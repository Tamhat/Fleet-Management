package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface FuelLogRepository {
    FuelLog save(FuelLog entity);
    Optional<FuelLog> findById(Long id);
    List<FuelLog> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
