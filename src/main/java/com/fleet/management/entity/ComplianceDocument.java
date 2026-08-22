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
@Table(name = "compliance_documents")
public class ComplianceDocument {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;
    private Long vehicleId;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private DocumentType documentType;
    private LocalDate issuedDate;
    private LocalDate expiryDate;
    private String fileUrl;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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