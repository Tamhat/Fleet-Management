package com.fleet.management.entity;

import java.util.List;

public class Vendor {

    private Long vendorId;
    private String garageName;
    private ServiceCategory serviceCategory;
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