package com.fleet.management.entity;

import java.time.LocalDateTime;
import java.util.List;

public class Trip {

    private Long tripId;
    private String originLocation;
    private String destinationLocation;
    private LocalDateTime plannedStartTime;
    private LocalDateTime plannedEndTime;
    private LocalDateTime actualStartTime;
    private LocalDateTime actualEndTime;
    private TripPurpose purpose;
    private Double distanceCovered;
    private TripStatus status;

    private TripAssignment tripAssignment;
    private Route route;
    private List<TelematicsEvent> telematicsEvents;

    // Enums
    public enum TripPurpose {
        DELIVERY,
        PASSENGER_TRANSPORT,
        INTERNAL
    }

    public enum TripStatus {
        PLANNED,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED
    }
}