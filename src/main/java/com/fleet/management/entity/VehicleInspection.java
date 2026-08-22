package com.fleet.management.entity;

import java.time.LocalDateTime;

public class VehicleInspection {

    private Long inspectionId;
    private Long vehicleId;
    private Long inspectorId;
    private InspectionType inspectionType;
    private String checklistData;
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