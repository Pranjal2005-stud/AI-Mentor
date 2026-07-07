package com.freightflow.notification_service.dto;

import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationRequest {
    private String email;

    private String message;

    private String type;
}
