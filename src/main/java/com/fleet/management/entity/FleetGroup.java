package com.fleet.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "fleet_groups")
public class FleetGroup {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long fleetGroupId;
    @NotBlank(message = "groupName is required")
    @NotBlank(message = "groupName is required")
    private String groupName;
    private Long ownerId;
    private Integer totalVehicles;
    @NotBlank(message = "region is required")
    @NotBlank(message = "region is required")
    private String region;

    private List<Vehicle> vehicles;

    // Enums
    public enum GroupType {
        DELIVERY_VANS,
        EXECUTIVE_CARS,
        HEAVY_TRUCKS
    }
}