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
@Table(name = "drivers")
public class Driver {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long driverId;
    @NotBlank(message = "name is required")
    @NotBlank(message = "name is required")
    private String name;
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid phone number format")
    @NotBlank(message = "phone is required")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid phone number format")
    @NotBlank(message = "phone is required")
    private String phone;
    @NotBlank(message = "employeeId is required")
    @NotBlank(message = "employeeId is required")
    private String employeeId;
    private LocalDate joinDate;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private DriverStatus status;
    private Double safetyScore;

    private DriverLicense driverLicense;
    private List<TripAssignment> tripAssignments;
    private List<IncidentReport> incidentReports;
    private List<TrafficViolation> trafficViolations;

    // Enums
    public enum DriverStatus {
        ACTIVE,
        ON_LEAVE,
        SUSPENDED,
        TERMINATED
    }
}