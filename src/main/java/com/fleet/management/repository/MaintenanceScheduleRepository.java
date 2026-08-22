package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface MaintenanceScheduleRepository {
    MaintenanceSchedule save(MaintenanceSchedule entity);
    Optional<MaintenanceSchedule> findById(Long id);
    List<MaintenanceSchedule> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
