package com.ridewave.ride.repository;

import com.ridewave.ride.entity.Ride;
import com.ridewave.ride.enums.RideStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RideRepository extends JpaRepository<Ride, String> {

    List<Ride> findByRiderId(String riderId);

    List<Ride> findByDriverId(String driverId);

    List<Ride> findByStatus(RideStatus status);

    Optional<Ride> findByIdAndRiderId(String id, String riderId);

    Optional<Ride> findByIdAndDriverId(String id, String driverId);
}