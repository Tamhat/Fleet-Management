package com.fleet.management.entity;

import java.time.LocalDate;

public class TrafficViolation {

    private Long violationId;
    private Long vehicleId;
    private Long driverId;
    private ViolationType violationType;
    private Double fineAmount;
    private LocalDate issuedDate;
    private ViolationStatus status;

    private Vehicle vehicle;
    private Driver driver;
    private Expense expense;

    // Enums
    public enum ViolationType {
        SPEEDING,
        RED_LIGHT,
        PARKING_FINE
    }

    public enum ViolationStatus {
        PENDING,
        PAID,
        DISPUTED
    }
}