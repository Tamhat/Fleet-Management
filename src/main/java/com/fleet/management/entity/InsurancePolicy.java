package com.fleet.management.entity;

import java.time.LocalDate;
import java.util.List;

public class InsurancePolicy {

    private Long policyId;
    private Long vehicleId;
    private String insuranceProvider;
    private String policyNumber;
    private Double coverageAmount;
    private LocalDate validFrom;
    private LocalDate validTo;
    private InsuranceStatus status;

    private Vehicle vehicle;
    private List<IncidentReport> incidentReports;

    // Enums
    public enum InsuranceStatus {
        ACTIVE,
        EXPIRED,
        CLAIMED
    }
}