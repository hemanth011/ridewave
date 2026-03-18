package com.ridewave.ride.dto;

import com.ridewave.ride.enums.RideStatus;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class RideResponse {

    private String id;
    private String riderId;
    private String driverId;
    private Double pickupLat;
    private Double pickupLng;
    private Double dropLat;
    private Double dropLng;
    private String pickupAddress;
    private String dropAddress;
    private RideStatus status;
    private Double fare;
    private Double distanceKm;
    private LocalDateTime createdAt;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
}