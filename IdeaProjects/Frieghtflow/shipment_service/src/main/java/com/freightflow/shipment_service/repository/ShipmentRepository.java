package com.freightflow.shipment_service.repository;

import com.freightflow.shipment_service.entity.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
}
