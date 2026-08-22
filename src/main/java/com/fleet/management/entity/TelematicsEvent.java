package com.fleet.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "telematics_events")
public class TelematicsEvent {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventId;
    private Long vehicleId;
    private Long tripId;
    private LocalDateTime timestamp;
    private Double latitude;
    private Double longitude;
    private Double speed;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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