package com.chargical.repository;

import com.chargical.entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentsRepository extends JpaRepository<Payments,Integer> {
}
