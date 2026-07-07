package com.freightflow.shipment_service.controller;

import com.freightflow.shipment_service.dto.ShipmentRequest;
import com.freightflow.shipment_service.dto.ShipmentResponse;
import com.freightflow.shipment_service.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/shipments")
@RequiredArgsConstructor
public class ShipmentController {
    private final ShipmentService shipmentService;

    @PostMapping
    public String createShipment(
            @RequestBody ShipmentRequest request) {

        return shipmentService.createShipment(request);
    }

    @GetMapping
    public List<ShipmentResponse> getAllShipments() {
        return shipmentService.getAllShipments();
    }
    @PutMapping("/{id}/status")
    public String updateStatus(
            @PathVariable Long id,
            @RequestParam String status){
        return shipmentService.updateStatus(id,status);
    }


}