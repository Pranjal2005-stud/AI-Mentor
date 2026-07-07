package com.freightflow.shipment_service.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.freightflow.shipment_service.config.RabbitMQConfig;
import com.freightflow.shipment_service.event.ShipmentCreatedEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShipmentProducer {
   private final RabbitTemplate rabbitTemplate;
   public void publishShipmentCreated(ShipmentCreatedEvent event) {
    rabbitTemplate.convertAndSend(
        RabbitMQConfig.EXCHANGE,
        RabbitMQConfig.ROUTING_KEY,
        event
    );
    System.out.println("Shipment Event Published");
   }
}
