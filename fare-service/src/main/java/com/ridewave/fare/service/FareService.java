package com.ridewave.fare.service;

import com.ridewave.fare.dto.FareRequest;
import com.ridewave.fare.dto.FareResponse;
import com.ridewave.fare.entity.FareRule;
import com.ridewave.fare.exception.AppException;
import com.ridewave.fare.repository.FareRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FareService {

    private final FareRuleRepository fareRuleRepository;

    public FareResponse calculateFare(FareRequest request) {

        FareRule rule = fareRuleRepository
                .findByVehicleType(request.getVehicleType())
                .orElseThrow(() -> new AppException(
                        "Vehicle type not found",
                        HttpStatus.NOT_FOUND));

        double distanceKm = calculateDistance(
                request.getPickupLat(), request.getPickupLng(),
                request.getDropLat(), request.getDropLng());

        double totalFare = (rule.getBaseFare()
                + (distanceKm * rule.getPerKmRate()))
                * rule.getSurgeMultiplier();

        return FareResponse.builder()
                .distanceKm(Math.round(distanceKm * 100.0) / 100.0)
                .baseFare(rule.getBaseFare())
                .surgeMultiplier(rule.getSurgeMultiplier())
                .totalFare(Math.round(totalFare * 100.0) / 100.0)
                .vehicleType(request.getVehicleType())
                .build();
    }

    // Haversine formula — calculates distance between two GPS points
    private double calculateDistance(double lat1, double lng1,
                                     double lat2, double lng2) {
        final int R = 6371;
        double latDistance = Math.toRadians(lat2 - lat1);
        double lngDistance = Math.toRadians(lng2 - lng1);
        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1))
                * Math.cos(Math.toRadians(lat2))
                * Math.sin(lngDistance / 2) * Math.sin(lngDistance / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }
}