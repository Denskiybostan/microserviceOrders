package com.example.shipping.controller;

import com.example.shipping.DTO.PayedOrder;
import com.example.shipping.service.ShippingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/shipping")
public class ControllerShipping {
    private final ShippingService shippingService;

    public ControllerShipping(ShippingService shippingService) {
        this.shippingService = shippingService;
    }

    @PostMapping
    public String createShip(@RequestBody PayedOrder payedOrder) {
        shippingService.shipOrder(payedOrder);
        return "заказ отправлен";
    }
}
