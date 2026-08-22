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
@Table(name = "insurance_policys")
public class InsurancePolicy {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long policyId;
    private Long vehicleId;
    @NotBlank(message = "insuranceProvider is required")
    @NotBlank(message = "insuranceProvider is required")
    private String insuranceProvider;
    @NotBlank(message = "policyNumber is required")
    @NotBlank(message = "policyNumber is required")
    private String policyNumber;
    @PositiveOrZero(message = "coverageAmount must be positive or zero")
    private Double coverageAmount;
    private LocalDate validFrom;
    private LocalDate validTo;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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