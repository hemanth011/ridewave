package com.ridewave.ride.service;

import com.ridewave.ride.dto.RideRequest;
import com.ridewave.ride.dto.RideResponse;
import com.ridewave.ride.entity.Ride;
import com.ridewave.ride.enums.RideStatus;
import com.ridewave.ride.exception.AppException;
import com.ridewave.ride.kafka.RideEventProducer;
import com.ridewave.ride.repository.RideRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RideService {

    private final RideRepository rideRepository;
    private final RideEventProducer rideEventProducer;

    public RideResponse requestRide(String riderId,
                                    RideRequest request) {
        Ride ride = Ride.builder()
                .riderId(riderId)
                .pickupLat(request.getPickupLat())
                .pickupLng(request.getPickupLng())
                .dropLat(request.getDropLat())
                .dropLng(request.getDropLng())
                .pickupAddress(request.getPickupAddress())
                .dropAddress(request.getDropAddress())
                .build();

        rideRepository.save(ride);
        rideEventProducer.sendRideRequestedEvent(ride);
        return mapToResponse(ride);
    }

    public RideResponse assignDriver(String rideId,
                                     String driverId) {
        Ride ride = getRideById(rideId);

        if (ride.getStatus() != RideStatus.REQUESTED) {
            throw new AppException(
                    "Ride is not in REQUESTED state",
                    HttpStatus.BAD_REQUEST);
        }

        ride.setDriverId(driverId);
        ride.setStatus(RideStatus.DRIVER_ASSIGNED);
        rideRepository.save(ride);
        rideEventProducer.sendRideStatusUpdatedEvent(ride);
        return mapToResponse(ride);
    }

    public RideResponse driverArrived(String rideId,
                                      String driverId) {
        Ride ride = getByIdAndDriver(rideId, driverId);

        if (ride.getStatus() != RideStatus.DRIVER_ASSIGNED) {
            throw new AppException(
                    "Invalid status transition",
                    HttpStatus.BAD_REQUEST);
        }

        ride.setStatus(RideStatus.DRIVER_ARRIVED);
        rideRepository.save(ride);
        rideEventProducer.sendRideStatusUpdatedEvent(ride);
        return mapToResponse(ride);
    }

    public RideResponse startRide(String rideId,
                                  String driverId) {
        Ride ride = getByIdAndDriver(rideId, driverId);

        if (ride.getStatus() != RideStatus.DRIVER_ARRIVED) {
            throw new AppException(
                    "Invalid status transition",
                    HttpStatus.BAD_REQUEST);
        }

        ride.setStatus(RideStatus.RIDE_STARTED);
        ride.setStartedAt(LocalDateTime.now());
        rideRepository.save(ride);
        rideEventProducer.sendRideStatusUpdatedEvent(ride);
        return mapToResponse(ride);
    }

    public RideResponse completeRide(String rideId,
                                     String driverId) {
        Ride ride = getByIdAndDriver(rideId, driverId);

        if (ride.getStatus() != RideStatus.RIDE_STARTED) {
            throw new AppException(
                    "Invalid status transition",
                    HttpStatus.BAD_REQUEST);
        }

        ride.setStatus(RideStatus.RIDE_COMPLETED);
        ride.setCompletedAt(LocalDateTime.now());
        rideRepository.save(ride);
        rideEventProducer.sendRideStatusUpdatedEvent(ride);
        return mapToResponse(ride);
    }

    public RideResponse cancelRide(String rideId,
                                   String userId) {
        Ride ride = getRideById(rideId);

        if (ride.getStatus() == RideStatus.RIDE_STARTED ||
                ride.getStatus() == RideStatus.RIDE_COMPLETED) {
            throw new AppException(
                    "Cannot cancel ride in current state",
                    HttpStatus.BAD_REQUEST);
        }

        ride.setStatus(RideStatus.CANCELLED);
        rideRepository.save(ride);
        rideEventProducer.sendRideStatusUpdatedEvent(ride);
        return mapToResponse(ride);
    }

    public List<RideResponse> getRiderHistory(String riderId) {
        return rideRepository.findByRiderId(riderId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<RideResponse> getDriverHistory(String driverId) {
        return rideRepository.findByDriverId(driverId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public RideResponse getRide(String rideId) {
        return mapToResponse(getRideById(rideId));
    }

    private Ride getRideById(String rideId) {
        return rideRepository.findById(rideId)
                .orElseThrow(() -> new AppException(
                        "Ride not found",
                        HttpStatus.NOT_FOUND));
    }

    private Ride getByIdAndDriver(String rideId,
                                  String driverId) {
        return rideRepository
                .findByIdAndDriverId(rideId, driverId)
                .orElseThrow(() -> new AppException(
                        "Ride not found",
                        HttpStatus.NOT_FOUND));
    }

    private RideResponse mapToResponse(Ride ride) {
        return RideResponse.builder()
                .id(ride.getId())
                .riderId(ride.getRiderId())
                .driverId(ride.getDriverId())
                .pickupLat(ride.getPickupLat())
                .pickupLng(ride.getPickupLng())
                .dropLat(ride.getDropLat())
                .dropLng(ride.getDropLng())
                .pickupAddress(ride.getPickupAddress())
                .dropAddress(ride.getDropAddress())
                .status(ride.getStatus())
                .fare(ride.getFare())
                .distanceKm(ride.getDistanceKm())
                .createdAt(ride.getCreatedAt())
                .startedAt(ride.getStartedAt())
                .completedAt(ride.getCompletedAt())
                .build();
    }
}