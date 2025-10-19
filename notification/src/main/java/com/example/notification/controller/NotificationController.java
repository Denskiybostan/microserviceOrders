package com.example.notification.controller;

import com.example.notification.DTO.SendingNotification;
import com.example.notification.service.ServiceNotification;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notification")
public class NotificationController {
    private  final ServiceNotification serviceNotification;

    public NotificationController(ServiceNotification serviceNotification) {
        this.serviceNotification = serviceNotification;
    }

    @PostMapping
    public String createNotification(SendingNotification sendingNotification) {
        serviceNotification.notificationOrder(sendingNotification);
        return "уведомление отправлено";

    }
}
