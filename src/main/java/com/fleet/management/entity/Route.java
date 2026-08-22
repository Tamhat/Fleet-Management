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
@Table(name = "routes")
public class Route {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long routeId;
    @NotBlank(message = "routeName is required")
    @NotBlank(message = "routeName is required")
    private String routeName;
    private List<String> waypoints;
    private Double estimatedDistance;
    private Long estimatedDuration;

    private List<Trip> trips;
}