package com.chargical.repository;

import com.chargical.entity.Stations;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StationsRepository extends JpaRepository<Stations,Integer> {
}
