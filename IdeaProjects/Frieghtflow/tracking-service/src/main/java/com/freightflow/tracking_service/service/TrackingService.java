package com.freightflow.tracking_service.service;

import com.freightflow.tracking_service.dto.TrackingRequest;
import com.freightflow.tracking_service.entity.Tracking;
import com.freightflow.tracking_service.repository.TrackingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TrackingService {

    private final TrackingRepository trackingRepository;

    public String updateTracking(TrackingRequest request) {

        Tracking tracking = new Tracking();

        tracking.setShipmentId(request.getShipmentId());
        tracking.setLocation(request.getLocation());
        tracking.setStatus(request.getStatus());

        trackingRepository.save(tracking);

        return "Tracking Updated Successfully";
    }

    public List<Tracking> getTracking(Long shipmentId) {

        return trackingRepository.findByShipmentId(shipmentId);
    }
}