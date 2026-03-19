package com.ridewave.fare.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fare_rules")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FareRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String vehicleType;

    @Column(nullable = false)
    private Double baseFare;

    @Column(nullable = false)
    private Double perKmRate;

    @Column(nullable = false)
    private Double perMinuteRate;

    @Column(nullable = false)
    private Double surgeMultiplier;
}