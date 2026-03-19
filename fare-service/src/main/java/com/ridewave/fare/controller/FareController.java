package com.ridewave.fare.controller;

import com.ridewave.fare.dto.FareRequest;
import com.ridewave.fare.dto.FareResponse;
import com.ridewave.fare.service.FareService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fare")
@RequiredArgsConstructor
public class FareController {

    private final FareService fareService;

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Fare service is running!");
    }

    @PostMapping("/calculate")
    public ResponseEntity<FareResponse> calculateFare(
            @Valid @RequestBody FareRequest request) {
        return ResponseEntity.ok(fareService.calculateFare(request));
    }
}