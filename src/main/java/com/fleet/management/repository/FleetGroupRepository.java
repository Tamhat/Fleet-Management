package com.fleet.management.repository;

import com.fleet.management.entity.FleetGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FleetGroupRepository extends JpaRepository<FleetGroup, Long> {
}
