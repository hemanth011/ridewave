package com.ridewave.ride.kafka;

import com.ridewave.ride.entity.Ride;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class RideEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendRideRequestedEvent(Ride ride) {
        Map<String, Object> event = new HashMap<>();
        event.put("rideId", ride.getId());
        event.put("riderId", ride.getRiderId());
        event.put("pickupAddress", ride.getPickupAddress());
        event.put("dropAddress", ride.getDropAddress());
        event.put("status", ride.getStatus().name());
        kafkaTemplate.send("ride-requested", event);
    }

    public void sendRideStatusUpdatedEvent(Ride ride) {
        Map<String, Object> event = new HashMap<>();
        event.put("rideId", ride.getId());
        event.put("riderId", ride.getRiderId());
        event.put("driverId", ride.getDriverId());
        event.put("status", ride.getStatus().name());
        kafkaTemplate.send("ride-status-updated", event);
    }
}