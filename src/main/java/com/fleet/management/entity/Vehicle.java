package com.fleet.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "vehicles")
public class Vehicle {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vehicleId;
    private Long fleetGroupId;
    @NotBlank(message = "make is required")
    @NotBlank(message = "make is required")
    private String make;
    @NotBlank(message = "model is required")
    @NotBlank(message = "model is required")
    private String model;
    private Integer year;
    @NotBlank(message = "registrationNumber is required")
    @NotBlank(message = "registrationNumber is required")
    private String registrationNumber;
    @NotBlank(message = "vin is required")
    @NotBlank(message = "vin is required")
    private String vin;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private FuelType fuelType;
    private Double odometerReading;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private VehicleStatus status;
    private LocalDate purchaseDate;

    private FleetGroup fleetGroup;
    private List<TripAssignment> tripAssignments;
    private List<ComplianceDocument> complianceDocuments;
    private MaintenanceSchedule maintenanceSchedule;
    private List<WorkOrder> workOrders;
    private List<FuelLog> fuelLogs;
    private List<VehicleInspection> vehicleInspections;
    private List<IncidentReport> incidentReports;
    private InsurancePolicy insurancePolicy;

    // Enums
    public enum VehicleType {
        VAN,
        TRUCK,
        CAR,
        BIKE
    }

    public enum FuelType {
        PETROL,
        DIESEL,
        ELECTRIC,
        HYBRID,
        CNG,
        LPG
    }

    public enum VehicleStatus {
        ACTIVE,
        IN_MAINTENANCE,
        OUT_OF_SERVICE,
        RETIRED
    }
}