package com.fleet.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "maintenance_schedules")
public class MaintenanceSchedule {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long scheduleId;
    private Long vehicleId;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private MaintenanceType maintenanceType;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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