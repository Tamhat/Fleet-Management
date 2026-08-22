package com.fleet.management.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class MaintenanceSchedule {

    private Long scheduleId;
    private Long vehicleId;
    private MaintenanceType maintenanceType;
    private TriggerType triggerType;
    private Double intervalValue;
    private Double nextDueOdometer;
    private LocalDate nextDueDate;
    private LocalDateTime lastServicedAt;

    private Vehicle vehicle;
    private List<WorkOrder> workOrders;

    // Enums
    public enum MaintenanceType {
        PREVENTIVE
    }

    public enum TriggerType {
        MILEAGE_BASED,
        TIME_BASED
    }
}