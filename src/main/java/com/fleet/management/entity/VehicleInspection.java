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
@Table(name = "vehicle_inspections")
public class VehicleInspection {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long inspectionId;
    private Long vehicleId;
    private Long inspectorId;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private InspectionType inspectionType;
    @NotBlank(message = "checklistData is required")
    @NotBlank(message = "checklistData is required")
    private String checklistData;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private InspectionResult result;
    private LocalDateTime inspectionDate;

    private Vehicle vehicle;

    // Enums
    public enum InspectionType {
        ROUTINE,
        PRE_TRIP,
        POST_ACCIDENT
    }

    public enum InspectionResult {
        PASS,
        FAIL,
        CONDITIONAL_PASS
    }
}