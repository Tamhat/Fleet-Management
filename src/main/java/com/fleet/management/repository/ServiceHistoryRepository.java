package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface ServiceHistoryRepository {
    ServiceHistory save(ServiceHistory entity);
    Optional<ServiceHistory> findById(Long id);
    List<ServiceHistory> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
