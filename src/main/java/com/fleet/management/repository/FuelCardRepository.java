package com.fleet.management.repository;

import com.fleet.management.entity.FuelCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuelCardRepository extends JpaRepository<FuelCard, Long> {
}
