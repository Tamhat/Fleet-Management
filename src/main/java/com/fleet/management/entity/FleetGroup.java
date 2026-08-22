package com.fleet.management.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class FleetGroup {

    private Long fleetGroupId;
    private String groupName;
    private Long ownerId;
    private Integer totalVehicles;
    private String region;

    private List<Vehicle> vehicles;

    // Enums
    public enum GroupType {
        DELIVERY_VANS,
        EXECUTIVE_CARS,
        HEAVY_TRUCKS
    }
}