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
@Table(name = "incident_reports")
public class IncidentReport {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long incidentId;
    private Long vehicleId;
    private Long driverId;
    private Long tripId;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private IncidentType incidentType;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private Severity severity;
    private String description;
    @NotBlank(message = "location is required")
    @NotBlank(message = "location is required")
    private String location;
    private LocalDateTime occurredAt;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    private Vehicle vehicle;
    private Driver driver;
    private Trip trip;
    private WorkOrder workOrder;
    private InsurancePolicy insurancePolicy;

    // Enums
    public enum IncidentType {
        ACCIDENT,
        BREAKDOWN,
        THEFT,
        DAMAGE
    }

    public enum Severity {
        MINOR,
        MAJOR,
        CRITICAL
    }

    public enum IncidentStatus {
        REPORTED,
        UNDER_INVESTIGATION,
        RESOLVED
    }
}