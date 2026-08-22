package com.fleet.management.entity;

import java.time.LocalDateTime;

public class TripAssignment {

    private Long assignmentId;
    private Long tripId;
    private Long vehicleId;
    private Long driverId;
    private LocalDateTime assignedAt;
    private Long assignedBy;

    private Trip trip;
    private Vehicle vehicle;
    private Driver driver;
} 