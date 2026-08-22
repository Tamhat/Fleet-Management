package com.fleet.management.repository;

import com.fleet.management.entity.TrafficViolation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrafficViolationRepository extends JpaRepository<TrafficViolation, Long> {
}
