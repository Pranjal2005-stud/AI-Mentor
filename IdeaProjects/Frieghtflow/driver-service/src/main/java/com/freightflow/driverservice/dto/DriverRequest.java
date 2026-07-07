package com.freightflow.driverservice.dto;

import lombok.Data;

@Data
public class DriverRequest {
    private String name;
    private String email;
    private String truckType;
    private Double rating;
}
