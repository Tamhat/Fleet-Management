package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface DriverLicenseRepository {
    DriverLicense save(DriverLicense entity);
    Optional<DriverLicense> findById(Long id);
    List<DriverLicense> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
