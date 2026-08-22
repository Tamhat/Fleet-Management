package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface FuelCardRepository {
    FuelCard save(FuelCard entity);
    Optional<FuelCard> findById(Long id);
    List<FuelCard> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
