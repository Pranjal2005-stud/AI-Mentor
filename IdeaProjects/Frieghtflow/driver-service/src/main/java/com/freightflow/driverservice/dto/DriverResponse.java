package com.freightflow.driverservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DriverResponse {
    private Long id;
    private String name;
    private String email;
    private String truckType;

    private Boolean availability;

    private Double rating;
}
