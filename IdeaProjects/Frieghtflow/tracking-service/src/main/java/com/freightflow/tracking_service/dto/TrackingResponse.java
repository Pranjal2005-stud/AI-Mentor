package com.freightflow.tracking_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor

public class TrackingResponse {
    private Long shipmentId;
    private String location;
    private String status;
}