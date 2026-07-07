package com.freightflow.tracking_service.repository;

import com.freightflow.tracking_service.entity.Tracking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrackingRepository extends JpaRepository<Tracking, Long> {

    List<Tracking> findByShipmentId(Long shipmentId);
}