package com.example.payment.controller;

import com.example.payment.DTO.PaymentDTO;
import com.example.payment.service.ServicePayment;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    private final ServicePayment servicePayment;

    public PaymentController(ServicePayment servicePayment) {
        this.servicePayment = servicePayment;
    }

    @PostMapping
    public String createPayment(@RequestBody PaymentDTO paymentDTO) {
        servicePayment.paymentOrder(paymentDTO);
        return "оплата отправлено";
    }
}
