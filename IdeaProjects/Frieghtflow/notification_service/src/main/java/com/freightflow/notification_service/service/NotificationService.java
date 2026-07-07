package com.freightflow.notification_service.service;
import com.freightflow.notification_service.dto.NotificationRequest;
import com.freightflow.notification_service.entity.Notification;
import com.freightflow.notification_service.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;
    public String sendNotification(NotificationRequest request){
        Notification notification = new Notification();
        notification.setEmail(request.getEmail());
        notification.setMessage(request.getMessage());
        notification.setType(request.getType());

        notification.setStatus("SENT");
        notification.setSentAt(LocalDateTime.now());
        notificationRepository.save(notification);
        log.info("Notification sent to: {}", request.getEmail().replaceAll("[\r\n]", ""));
        return "Notification Sent Successfully";
    } 
    public List<Notification> getAllNotifications() {

        return notificationRepository.findAll();
    }
}
