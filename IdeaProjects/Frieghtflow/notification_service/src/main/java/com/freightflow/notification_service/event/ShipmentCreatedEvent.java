package com.freightflow.notification_service.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentCreatedEvent {
    private Long shipmentId;
    private String customerEmail;
    private String status;
}
