package com.fleet.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "trips")
public class Trip {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tripId;
    @NotBlank(message = "originLocation is required")
    @NotBlank(message = "originLocation is required")
    private String originLocation;
    @NotBlank(message = "destinationLocation is required")
    @NotBlank(message = "destinationLocation is required")
    private String destinationLocation;
    private LocalDateTime plannedStartTime;
    private LocalDateTime plannedEndTime;
    private LocalDateTime actualStartTime;
    private LocalDateTime actualEndTime;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private TripPurpose purpose;
    private Double distanceCovered;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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