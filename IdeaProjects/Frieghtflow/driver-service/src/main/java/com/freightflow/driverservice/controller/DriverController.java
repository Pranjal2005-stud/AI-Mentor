package com.freightflow.driverservice.controller;

import com.freightflow.driverservice.dto.DriverRequest;
import com.freightflow.driverservice.entity.Driver;
import com.freightflow.driverservice.service.DriverService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @PostMapping
    public String createDriver(
            @RequestBody DriverRequest request) {

        return driverService.createDriver(request);
    }

    @GetMapping
    public List<Driver> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    @GetMapping("/available")
    public List<Driver> getAvailableDrivers() {
        return driverService.getAvailableDrivers();
    }

    @PutMapping("/{id}/availability")
    public String updateAvailability(
            @PathVariable Long id,
            @RequestParam Boolean availability) {

        return driverService.updateAvailability(
                id,
                availability
        );
    }
}