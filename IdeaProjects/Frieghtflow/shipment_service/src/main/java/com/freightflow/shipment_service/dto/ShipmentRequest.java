package com.freightflow.shipment_service.dto;

import lombok.Data;

@Data
public class ShipmentRequest {
    private String source;
    private String destination;
    private Double weight;
    private String customerEmail;
}
