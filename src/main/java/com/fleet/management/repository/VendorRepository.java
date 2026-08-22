package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface VendorRepository {
    Vendor save(Vendor entity);
    Optional<Vendor> findById(Long id);
    List<Vendor> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
