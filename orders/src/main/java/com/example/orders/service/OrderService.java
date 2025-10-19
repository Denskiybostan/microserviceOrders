package com.example.orders.service;

import com.example.orders.model.Orders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final KafkaTemplate <String, Orders> kafkaTemplate;
    private static final String TOPIC = "new_order";
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);


    public OrderService(KafkaTemplate<String, Orders> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(Orders orders) {
        kafkaTemplate.send(TOPIC, orders.getId(), orders);
        System.out.println("Заказ отправлен" + orders);
    }


}
