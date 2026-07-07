package com.freightflow.allocation_services.dto;

import lombok.Data;

@Data
public class DriverResponse {

    private Long id;
    private String name;
    private String truckType;
    private Boolean availability;
}