package com.example.payment.service;

import com.example.payment.DTO.PaymentDTO;
import com.example.payment.model.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class ServicePayment {
    private final KafkaTemplate<String, Payment> kafkaTemplate;
    private static final Logger log = LoggerFactory.getLogger(ServicePayment.class);


    public ServicePayment(KafkaTemplate<String, Payment> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    @KafkaListener(topics = "new_orders", groupId = "payment-group")
    public void paymentOrder(PaymentDTO paymentDTO) {
        Payment payment = new Payment();
        payment.setAmount(paymentDTO.getAmount());
        payment.setId(paymentDTO.getId());
        payment.setStatus("PAYED");
        kafkaTemplate.send("payed_orders", payment);
        log.info("Оплата для заказа {} отправлена в Kafka-топик 'payed_orders'", paymentDTO.getId());

    }
}
