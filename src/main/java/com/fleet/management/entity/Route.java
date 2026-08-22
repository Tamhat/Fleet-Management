package com.fleet.management.entity;

import java.util.List;

public class Route {

    private Long routeId;
    private String routeName;
    private List<String> waypoints;
    private Double estimatedDistance;
    private Long estimatedDuration;

    private List<Trip> trips;
}