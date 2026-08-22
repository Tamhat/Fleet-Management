package com.fleet.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "expenses")
public class Expense {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long expenseId;
    private Long vehicleId;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private ExpenseCategory category;
    @PositiveOrZero(message = "amount must be positive or zero")
    private Double amount;
    private LocalDate expenseDate;
    private Long referenceId;
    @NotBlank(message = "referenceType is required")
    @NotBlank(message = "referenceType is required")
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