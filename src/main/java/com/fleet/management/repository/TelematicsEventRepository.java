package com.fleet.management.repository;

import com.fleet.management.entity.TelematicsEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TelematicsEventRepository extends JpaRepository<TelematicsEvent, Long> {
}
