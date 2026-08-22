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
@Table(name = "fuel_cards")
public class FuelCard {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;
    private Long vehicleId;
    private Long driverId;
    @NotBlank(message = "cardNumber is required")
    @NotBlank(message = "cardNumber is required")
    private String cardNumber;
    private Double monthlyLimit;
    @Enumerated(EnumType.STRING)
    @Enumerated(EnumType.STRING)
    private CardStatus status;

    private List<FuelLog> fuelLogs;

    // Enums
    public enum CardStatus {
        ACTIVE,
        BLOCKED,
        EXPIRED
    }
}