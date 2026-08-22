package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface TelematicsEventRepository {
    TelematicsEvent save(TelematicsEvent entity);
    Optional<TelematicsEvent> findById(Long id);
    List<TelematicsEvent> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
