package com.fleet.management.entity;

import java.util.List;

public class FuelCard {

    private Long cardId;
    private Long vehicleId;
    private Long driverId;
    private String cardNumber;
    private Double monthlyLimit;
    private CardStatus status;

    private List<FuelLog> fuelLogs;

    // Enums
    public enum CardStatus {
        ACTIVE,
        BLOCKED,
        EXPIRED
    }
}