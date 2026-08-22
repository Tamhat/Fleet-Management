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
@Table(name = "geofences")
public class Geofence {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long geofenceId;
    @NotBlank(message = "geofenceName is required")
    @NotBlank(message = "geofenceName is required")
    private String geofenceName;
    private List<String> boundaryCoordinates;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private AlertType alertType;

    private List<TelematicsEvent> telematicsEvents;

    // Enums
    public enum AlertType {
        ENTRY_ALERT,
        EXIT_ALERT
    }
}