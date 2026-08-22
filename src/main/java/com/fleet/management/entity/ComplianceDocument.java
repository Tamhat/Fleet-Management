package com.fleet.management.entity;

import java.time.LocalDate;

public class ComplianceDocument {

    private Long documentId;
    private Long vehicleId;
    private DocumentType documentType;
    private LocalDate issuedDate;
    private LocalDate expiryDate;
    private String fileUrl;
    private DocumentStatus status;

    private Vehicle vehicle;

    // Enums
    public enum DocumentType {
        REGISTRATION,
        INSURANCE,
        FITNESS_CERTIFICATE,
        PERMIT
    }

    public enum DocumentStatus {
        VALID,
        EXPIRING_SOON,
        EXPIRED
    }
}