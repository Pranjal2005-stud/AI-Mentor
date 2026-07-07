package com.freightflow.tracking_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TrackingRequest {

    private Long shipmentId;
    private String location;
    private String status;
}