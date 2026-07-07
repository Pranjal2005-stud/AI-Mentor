package com.freightflow.notification_service.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.freightflow.notification_service.config.RabbitMQConfig;
import com.freightflow.notification_service.entity.Notification;
import com.freightflow.notification_service.event.ShipmentCreatedEvent;
import com.freightflow.notification_service.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;
import java.time.LocalDateTime;
@Service
@RequiredArgsConstructor
public class NotificationConsumer {
    private final NotificationRepository notificationRepository;
    @RabbitListener(queues= RabbitMQConfig.QUEUE)
     public void consumeShipmentCreatedEvent(
            ShipmentCreatedEvent event) {
                Notification notification= new Notification();
                notification.setEmail(event.getCustomerEmail());
                notification.setMessage("Shipment #" + event.getShipmentId()
                        + " has been created successfully.");
                        notification.setType("EMAIL");
                        notification.setStatus("SENT");
                        notification.setSentAt(LocalDateTime.now());
                        notificationRepository.save(notification);
                        System.out.println("==================================");
        System.out.println("Notification Received");
        System.out.println("Shipment Id : " + event.getShipmentId());
        System.out.println("Email       : " + event.getCustomerEmail());
        System.out.println("==================================");
            }
}
