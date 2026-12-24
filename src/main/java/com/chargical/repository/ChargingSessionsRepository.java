package com.chargical.repository;

import com.chargical.entity.ChargingSessions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChargingSessionsRepository extends JpaRepository<ChargingSessions,Integer> {
}
