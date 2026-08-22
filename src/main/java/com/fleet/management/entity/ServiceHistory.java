package com.fleet.management.entity;

import java.time.LocalDateTime;
import java.util.List;

public class ServiceHistory {

    private Long logId;
    private Long vehicleId;
    private Long workOrderId;
    private LocalDateTime serviceDate;
    private String workPerformed;
    private List<String> partsReplaced;
    private Double odometerAtService;
    private Double cost;

    private Vehicle vehicle;
    private WorkOrder workOrder;
}