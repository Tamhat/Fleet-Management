package com.fleet.management.entity;

import java.time.LocalDateTime;

public class FuelLog {

    private Long fuelLogId;
    private Long vehicleId;
    private Long driverId;
    private String fuelStationLocation;
    private Double quantityFilled;
    private Double costPerUnit;
    private Double totalCost;
    private Double odometerAtFillUp;
    private LocalDateTime timestamp;

    private Vehicle vehicle;
    private Driver driver;
    private FuelCard fuelCard;
    private Expense expense;
}