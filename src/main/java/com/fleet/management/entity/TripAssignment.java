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
@Table(name = "trip_assignments")
public class TripAssignment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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