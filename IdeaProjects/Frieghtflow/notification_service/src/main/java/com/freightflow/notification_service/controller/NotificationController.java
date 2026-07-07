package com.freightflow.notification_service.controller;

import com.freightflow.notification_service.dto.NotificationRequest;
import com.freightflow.notification_service.entity.Notification;
import com.freightflow.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;
    @PostMapping
    public String sendNotification(@RequestBody NotificationRequest request) {
        return notificationService.sendNotification(request);
    }
    @GetMapping
    public List<Notification> getAllNotification() {
        return notificationService.getAllNotifications();
    }
}
