package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface TripRepository {
    Trip save(Trip entity);
    Optional<Trip> findById(Long id);
    List<Trip> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
