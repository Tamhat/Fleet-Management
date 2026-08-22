package com.fleet.management.entity;

import java.time.LocalDateTime;

public class IncidentReport {

    private Long incidentId;
    private Long vehicleId;
    private Long driverId;
    private Long tripId;
    private IncidentType incidentType;
    private Severity severity;
    private String description;
    private String location;
    private LocalDateTime occurredAt;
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