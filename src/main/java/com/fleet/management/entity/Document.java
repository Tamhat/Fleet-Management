package com.fleet.management.entity;

import java.time.LocalDateTime;

public class Document {

    private Long documentId;
    private Long referenceId;
    private String referenceType;
    private DocumentType documentType;
    private String fileUrl;
    private LocalDateTime uploadedAt;

    // Enums
    public enum DocumentType {
        REGISTRATION_COPY,
        INSURANCE_COPY,
        ACCIDENT_PHOTO,
        INSPECTION_REPORT
    }
}