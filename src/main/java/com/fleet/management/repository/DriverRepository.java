package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface DriverRepository {
    Driver save(Driver entity);
    Optional<Driver> findById(String id);
    List<Driver> findAll();
    void deleteById(String id);
    boolean existsById(String id);
    long count();
}
