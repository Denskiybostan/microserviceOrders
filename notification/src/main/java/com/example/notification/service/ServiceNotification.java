package com.example.notification.service;

import com.example.notification.DTO.SendingNotification;
import com.example.notification.model.Notification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ServiceNotification {
    private final KafkaTemplate<String, Notification> kafkaTemplate;
    private static final Logger log = LoggerFactory.getLogger(ServiceNotification.class);


    public ServiceNotification(KafkaTemplate<String, Notification> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    @KafkaListener(topics = "sent_orders", groupId = "notification-group")
    public void notificationOrder(SendingNotification sendingNotification) {
        Notification notification = new Notification();
        notification.setDateTime(LocalDateTime.now());
        notification.setId(sendingNotification.getId());
        notification.setMessage(sendingNotification.getMessage());
        log.info("Уведомление {} для заказа {} отправлено", sendingNotification.getId(), sendingNotification.getMessage());
    }
}
