package com.example.shipping.service;

import com.example.shipping.DTO.PayedOrder;
import com.example.shipping.model.Shipping;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ShippingService {
    private final KafkaTemplate<String, Shipping> kafkaTemplate;
    private static final Logger log = LoggerFactory.getLogger(ShippingService.class);

    public ShippingService(KafkaTemplate<String, Shipping> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    @KafkaListener(topics = "payed_orders", groupId = "shipping-group")
    public void shipOrder(PayedOrder payedOrder) {
        Shipping shipping = new Shipping();
        shipping.setId(payedOrder.getOrderId());
        shipping.setDateTime(LocalDateTime.now());
        shipping.setStatus("SENT");
        kafkaTemplate.send("sent_orders", shipping);
        log.info("Заказ {} отправлен", payedOrder.getOrderId());
    }
}
