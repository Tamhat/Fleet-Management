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
@Table(name = "fuel_logs")
public class FuelLog {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fuelLogId;
    private Long vehicleId;
    private Long driverId;
    @NotBlank(message = "fuelStationLocation is required")
    @NotBlank(message = "fuelStationLocation is required")
    private String fuelStationLocation;
    private Double quantityFilled;
    @PositiveOrZero(message = "costPerUnit must be positive or zero")
    private Double costPerUnit;
    @PositiveOrZero(message = "totalCost must be positive or zero")
    private Double totalCost;
    private Double odometerAtFillUp;
    private LocalDateTime timestamp;

    private Vehicle vehicle;
    private Driver driver;
    private FuelCard fuelCard;
    private Expense expense;
}