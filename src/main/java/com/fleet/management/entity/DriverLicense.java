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
@Table(name = "driver_licenses")
public class DriverLicense {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long licenseId;
    private Long driverId;
    @NotBlank(message = "licenseNumber is required")
    @NotBlank(message = "licenseNumber is required")
    private String licenseNumber;
    @NotBlank(message = "licenseClass is required")
    @NotBlank(message = "licenseClass is required")
    private String licenseClass;
    private LocalDate issuedDate;
    private LocalDate expiryDate;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus;

    // Enums
    public enum VerificationStatus {
        VERIFIED,
        PENDING,
        EXPIRED
    }
}