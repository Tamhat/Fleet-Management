package com.fleet.management.entity;

import java.time.LocalDateTime;

public class TelematicsEvent {

    private Long eventId;
    private Long vehicleId;
    private Long tripId;
    private LocalDateTime timestamp;
    private Double latitude;
    private Double longitude;
    private Double speed;
    private EventType eventType;

    private Vehicle vehicle;
    private Trip trip;
    private Geofence geofence;

    // Enums
    public enum EventType {
        NORMAL,
        HARSH_BRAKING,
        HARSH_ACCELERATION,
        IDLING,
        SPEEDING
    }
}