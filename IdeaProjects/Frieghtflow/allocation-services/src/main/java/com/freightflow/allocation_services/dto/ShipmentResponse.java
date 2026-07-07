package com.freightflow.allocation_services.dto;

import lombok.Data;

@Data
public class ShipmentResponse {

    private Long id;
    private String source;
    private String destination;
    private String status;
}