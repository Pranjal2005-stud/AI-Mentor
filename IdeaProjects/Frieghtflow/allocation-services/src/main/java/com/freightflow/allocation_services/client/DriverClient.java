package com.freightflow.allocation_services.client;

import com.freightflow.allocation_services.dto.DriverResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "DRIVER-SERVICE")
public interface DriverClient {
    @GetMapping("/drivers/available")
    List<DriverResponse> getAvailableDrivers();

    @PutMapping("/drivers/{id}/availability")
    String updateAvailability(@PathVariable Long id, @RequestParam Boolean availability);
}
