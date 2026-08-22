package com.fleet.management.entity;

import java.util.List;

public class Geofence {

    private Long geofenceId;
    private String geofenceName;
    private List<String> boundaryCoordinates;
    private AlertType alertType;

    private List<TelematicsEvent> telematicsEvents;

    // Enums
    public enum AlertType {
        ENTRY_ALERT,
        EXIT_ALERT
    }
}