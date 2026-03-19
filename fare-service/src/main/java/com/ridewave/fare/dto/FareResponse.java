package com.ridewave.fare.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FareResponse {

    private Double distanceKm;
    private Double baseFare;
    private Double surgeMultiplier;
    private Double totalFare;
    private String vehicleType;
}