package com.ridewave.ride.enums;

public enum RideStatus {
    REQUESTED,        // Rider just booked
    DRIVER_ASSIGNED,  // Driver accepted
    DRIVER_ARRIVED,   // Driver reached pickup point
    RIDE_STARTED,     // Trip in progress
    RIDE_COMPLETED,   // Trip finished
    CANCELLED         // Cancelled by rider or driver
}
