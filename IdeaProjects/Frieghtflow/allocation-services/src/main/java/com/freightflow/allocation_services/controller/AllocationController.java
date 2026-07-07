package com.freightflow.allocation_services.controller;

import com.freightflow.allocation_services.dto.DriverResponse;
import com.freightflow.allocation_services.service.AllocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/allocation")
@RequiredArgsConstructor
public class AllocationController {

    private final AllocationService allocationService;

    @PostMapping("/{shipmentId}")
    public DriverResponse allocate(@PathVariable Long shipmentId) {
        return allocationService.allocateDriver(shipmentId);
    }
}
