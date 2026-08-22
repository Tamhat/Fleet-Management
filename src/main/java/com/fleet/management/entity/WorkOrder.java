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
@Table(name = "work_orders")
public class WorkOrder {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workOrderId;
    private Long vehicleId;
    private String issueDescription;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private Priority priority;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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