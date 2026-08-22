package com.fleet.management.entity;

import java.time.LocalDate;

public class Expense {

    private Long expenseId;
    private Long vehicleId;
    private ExpenseCategory category;
    private Double amount;
    private LocalDate expenseDate;
    private Long referenceId;
    private String referenceType;

    private Vehicle vehicle;
    private FuelLog fuelLog;
    private WorkOrder workOrder;
    private TrafficViolation trafficViolation;

    // Enums
    public enum ExpenseCategory {
        FUEL,
        MAINTENANCE,
        TOLL,
        FINE,
        INSURANCE
    }
}