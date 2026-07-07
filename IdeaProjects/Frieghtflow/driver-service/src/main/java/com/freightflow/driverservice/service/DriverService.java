package com.freightflow.driverservice.service;

import com.freightflow.driverservice.dto.DriverRequest;
import com.freightflow.driverservice.entity.Driver;
import com.freightflow.driverservice.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {

    private final DriverRepository driverRepository;

    public String createDriver(DriverRequest request) {

        Driver driver = new Driver();

        driver.setName(request.getName());
        driver.setEmail(request.getEmail());
        driver.setTruckType(request.getTruckType());
        driver.setRating(request.getRating());
        driver.setAvailability(true);

        driverRepository.save(driver);

        return "Driver Added Successfully";
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public List<Driver> getAvailableDrivers() {
        return driverRepository.findByAvailability(true);
    }

    public String updateAvailability(
            Long id,
            Boolean availability) {

        Driver driver = driverRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Driver Not Found"));

        driver.setAvailability(availability);

        driverRepository.save(driver);

        return "Availability Updated";
    }
}