package com.fleet.management.entity;

import java.time.LocalDate;

public class DriverLicense {

    private Long licenseId;
    private Long driverId;
    private String licenseNumber;
    private String licenseClass;
    private LocalDate issuedDate;
    private LocalDate expiryDate;
    private VerificationStatus verificationStatus;

    // Enums
    public enum VerificationStatus {
        VERIFIED,
        PENDING,
        EXPIRED
    }
}