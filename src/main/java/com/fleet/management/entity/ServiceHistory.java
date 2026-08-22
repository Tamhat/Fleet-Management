package com.fleet.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "service_historys")
public class ServiceHistory {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;
    private Long vehicleId;
    private Long workOrderId;
    private LocalDateTime serviceDate;
    @NotBlank(message = "workPerformed is required")
    @NotBlank(message = "workPerformed is required")
    private String workPerformed;
    private List<String> partsReplaced;
    private Double odometerAtService;
    @PositiveOrZero(message = "cost must be positive or zero")
    private Double cost;

    private Vehicle vehicle;
    private WorkOrder workOrder;
}