package com.fleet.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "vendors")
public class Vendor {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long vendorId;
    @NotBlank(message = "garageName is required")
    @NotBlank(message = "garageName is required")
    private String garageName;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private ServiceCategory serviceCategory;
    @NotBlank(message = "contactInfo is required")
    @NotBlank(message = "contactInfo is required")
    private String contactInfo;
    private Double rating;
    private Boolean isVerified;

    private List<WorkOrder> workOrders;

    // Enums
    public enum ServiceCategory {
        GENERAL,
        ELECTRICAL,
        BODY_SHOP
    }
}