package com.fleet.management.entity;

import java.time.LocalDate;
import java.util.List;

public class Driver {

    private Long driverId;
    private String name;
    private String phone;
    private String employeeId;
    private LocalDate joinDate;
    private DriverStatus status;
    private Double safetyScore;

    private DriverLicense driverLicense;
    private List<TripAssignment> tripAssignments;
    private List<IncidentReport> incidentReports;
    private List<TrafficViolation> trafficViolations;

    // Enums
    public enum DriverStatus {
        ACTIVE,
        ON_LEAVE,
        SUSPENDED,
        TERMINATED
    }
}