package com.example.orders.controller;

import com.example.orders.model.Orders;
import com.example.orders.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @PostMapping
    public String createOrder(@RequestBody Orders orders) {
        orderService.sendOrder(orders);
        return "заказ принят и отправлен";
    }

}
