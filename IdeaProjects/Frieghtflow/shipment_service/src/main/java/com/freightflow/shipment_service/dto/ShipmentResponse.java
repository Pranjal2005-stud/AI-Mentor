package com.freightflow.shipment_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShipmentResponse {

    private Long id;

    private String source;

    private String destination;

    private Double weight;

    private String status;

    private String customerEmail;
}