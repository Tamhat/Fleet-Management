package com.fleet.management.entity;

import java.time.LocalDate;
import java.util.List;

public class Vehicle {

    private Long vehicleId;
    private Long fleetGroupId;
    private String make;
    private String model;
    private Integer year;
    private String registrationNumber;
    private String vin;
    private VehicleType vehicleType;
    private FuelType fuelType;
    private Double odometerReading;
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