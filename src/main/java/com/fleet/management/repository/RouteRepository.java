package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface RouteRepository {
    Route save(Route entity);
    Optional<Route> findById(Long id);
    List<Route> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
