package com.freightflow.allocation_services.service;

import com.freightflow.allocation_services.client.DriverClient;
import com.freightflow.allocation_services.client.ShipmentClient;
import com.freightflow.allocation_services.dto.DriverResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AllocationService {

    private final DriverClient driverClient;
    private final ShipmentClient shipmentClient;

    public DriverResponse allocateDriver(Long shipmentId) {
        List<DriverResponse> drivers = driverClient.getAvailableDrivers();
        if (drivers.isEmpty()) {
            throw new RuntimeException("No drivers available");
        }
        DriverResponse driver = drivers.get(0);
        driverClient.updateAvailability(driver.getId(), false);
        shipmentClient.updateStatus(shipmentId, "ALLOCATED");
        return driver;
    }
}
