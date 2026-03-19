package com.ridewave.fare.repository;

import com.ridewave.fare.entity.FareRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FareRuleRepository extends JpaRepository<FareRule, Long> {

    Optional<FareRule> findByVehicleType(String vehicleType);
}