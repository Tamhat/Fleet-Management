package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface GeofenceRepository {
    Geofence save(Geofence entity);
    Optional<Geofence> findById(Long id);
    List<Geofence> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
