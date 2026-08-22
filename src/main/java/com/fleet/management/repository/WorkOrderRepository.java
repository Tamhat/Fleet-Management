package com.fleet.management.repository;

import java.util.List;
import java.util.Optional;

public interface WorkOrderRepository {
    WorkOrder save(WorkOrder entity);
    Optional<WorkOrder> findById(Long id);
    List<WorkOrder> findAll();
    void deleteById(Long id);
    boolean existsById(Long id);
    long count();
}
