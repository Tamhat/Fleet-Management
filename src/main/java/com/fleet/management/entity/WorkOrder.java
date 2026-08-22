package com.fleet.management.entity;

import java.time.LocalDateTime;

public class WorkOrder {

    private Long workOrderId;
    private Long vehicleId;
    private String issueDescription;
    private Priority priority;
    private WorkOrderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    private Vehicle vehicle;
    private Vendor vendor;
    private ServiceHistory serviceHistory;
    private Expense expense;
    private MaintenanceSchedule maintenanceSchedule;

    // Enums
    public enum Priority {
        ROUTINE,
        URGENT,
        CRITICAL
    }

    public enum WorkOrderStatus {
        OPEN,
        ASSIGNED,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED
    }
}