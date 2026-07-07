package com.freightflow.shipment_service.service;

import com.freightflow.shipment_service.dto.ShipmentRequest;
import com.freightflow.shipment_service.dto.ShipmentResponse;
import com.freightflow.shipment_service.entity.Shipment;
import com.freightflow.shipment_service.repository.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.freightflow.shipment_service.event.ShipmentCreatedEvent;
import com.freightflow.shipment_service.producer.ShipmentProducer;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShipmentService {
    private final ShipmentRepository shipmentRepository;
    private final ShipmentProducer shipmentProducer;

    public String createShipment(ShipmentRequest request){
        Shipment shipment = new Shipment();

        shipment.setSource(request.getSource());
        shipment.setDestination(
                request.getDestination());
        shipment.setWeight(request.getWeight());
        shipment.setCustomerEmail(
                request.getCustomerEmail());
        shipment.setStatus("CREATED");

        Shipment savedShipment = shipmentRepository.save(shipment);
    
        ShipmentCreatedEvent event= new ShipmentCreatedEvent(
            shipment.getId(),
            shipment.getCustomerEmail(),
            shipment.getStatus()
        );
        shipmentProducer.publishShipmentCreated(event);
        return "Status Updated Successfully";
    }
    public String updateStatus(Long id, String status) {
        Shipment shipment = shipmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shipment not found"));
        shipment.setStatus(status);
        shipmentRepository.save(shipment);
        return "Status Updated Successfully";
    }

    public List<ShipmentResponse> getAllShipments(){
        return shipmentRepository.findAll().stream()
                .map(s -> new ShipmentResponse(s.getId(), s.getSource(), s.getDestination(), s.getWeight(), s.getStatus(), s.getCustomerEmail()))
                .toList();
    }
}
