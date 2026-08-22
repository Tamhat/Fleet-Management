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
@Table(name = "documents")
public class Document {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;
    private Long referenceId;
    @NotBlank(message = "referenceType is required")
    @NotBlank(message = "referenceType is required")
    private String referenceType;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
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