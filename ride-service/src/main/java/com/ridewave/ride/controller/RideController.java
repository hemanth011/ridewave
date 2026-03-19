package com.ridewave.ride.controller;

import com.ridewave.ride.dto.RideRequest;
import com.ridewave.ride.dto.RideResponse;
import com.ridewave.ride.service.JwtService;
import com.ridewave.ride.service.RideService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;
    private final JwtService jwtService;

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Ride service is running!");
    }

    @PostMapping("/request")
    @PreAuthorize("hasRole('RIDER')")
    public ResponseEntity<RideResponse> requestRide(
            @RequestHeader("Authorization") String authHeader,
            @Valid @RequestBody RideRequest request) {
        String riderId = jwtService.extractUserId(
                authHeader.substring(7));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(rideService.requestRide(riderId, request));
    }

    @PutMapping("/{rideId}/assign-driver")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<RideResponse> assignDriver(
            @PathVariable String rideId,
            @RequestHeader("Authorization") String authHeader) {
        String driverId = jwtService.extractUserId(
                authHeader.substring(7));
        return ResponseEntity.ok(
                rideService.assignDriver(rideId, driverId));
    }

    @PutMapping("/{rideId}/driver-arrived")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<RideResponse> driverArrived(
            @PathVariable String rideId,
            @RequestHeader("Authorization") String authHeader) {
        String driverId = jwtService.extractUserId(
                authHeader.substring(7));
        return ResponseEntity.ok(
                rideService.driverArrived(rideId, driverId));
    }

    @PutMapping("/{rideId}/start")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<RideResponse> startRide(
            @PathVariable String rideId,
            @RequestHeader("Authorization") String authHeader) {
        String driverId = jwtService.extractUserId(
                authHeader.substring(7));
        return ResponseEntity.ok(
                rideService.startRide(rideId, driverId));
    }

    @PutMapping("/{rideId}/complete")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<RideResponse> completeRide(
            @PathVariable String rideId,
            @RequestHeader("Authorization") String authHeader) {
        String driverId = jwtService.extractUserId(
                authHeader.substring(7));
        return ResponseEntity.ok(
                rideService.completeRide(rideId, driverId));
    }

    @PutMapping("/{rideId}/cancel")
    public ResponseEntity<RideResponse> cancelRide(
            @PathVariable String rideId,
            @RequestHeader("Authorization") String authHeader) {
        String userId = jwtService.extractUserId(
                authHeader.substring(7));
        return ResponseEntity.ok(
                rideService.cancelRide(rideId, userId));
    }

    @GetMapping("/my-rides")
    @PreAuthorize("hasRole('RIDER')")
    public ResponseEntity<List<RideResponse>> getRiderHistory(
            @RequestHeader("Authorization") String authHeader) {
        String riderId = jwtService.extractUserId(
                authHeader.substring(7));
        return ResponseEntity.ok(
                rideService.getRiderHistory(riderId));
    }

    @GetMapping("/driver-rides")
    @PreAuthorize("hasRole('DRIVER')")
    public ResponseEntity<List<RideResponse>> getDriverHistory(
            @RequestHeader("Authorization") String authHeader) {
        String driverId = jwtService.extractUserId(
                authHeader.substring(7));
        return ResponseEntity.ok(
                rideService.getDriverHistory(driverId));
    }

    @GetMapping("/{rideId}")
    public ResponseEntity<RideResponse> getRide(
            @PathVariable String rideId) {
        return ResponseEntity.ok(rideService.getRide(rideId));
    }
}