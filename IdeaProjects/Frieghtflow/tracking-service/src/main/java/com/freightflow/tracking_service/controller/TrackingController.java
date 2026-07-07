package com.freightflow.tracking_service.controller;

import com.freightflow.tracking_service.dto.TrackingRequest;
import com.freightflow.tracking_service.entity.Tracking;
import com.freightflow.tracking_service.service.TrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tracking")
@RequiredArgsConstructor
public class TrackingController {

    private final TrackingService trackingService;

    @GetMapping("/test")
    public String test() {
        return "Tracking Controller Working";
    }

    @PostMapping
    public String updateTracking(
            @RequestBody TrackingRequest request) {

        return trackingService.updateTracking(request);
    }

    @GetMapping("/{shipmentId}")
    public List<Tracking> getTracking(
            @PathVariable Long shipmentId) {

        return trackingService.getTracking(shipmentId);
    }
}