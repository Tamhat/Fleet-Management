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
@Table(name = "traffic_violations")
public class TrafficViolation {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long violationId;
    private Long vehicleId;
    private Long driverId;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private ViolationType violationType;
    @PositiveOrZero(message = "fineAmount must be positive or zero")
    private Double fineAmount;
    private LocalDate issuedDate;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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