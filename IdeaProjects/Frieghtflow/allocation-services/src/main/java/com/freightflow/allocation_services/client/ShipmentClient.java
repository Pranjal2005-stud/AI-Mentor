package com.freightflow.allocation_services.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "SHIPMENT-SERVICE")
public interface ShipmentClient {
    @PutMapping("/shipments/{id}/status")
    String updateStatus(@PathVariable Long id, @RequestParam String status);
}
