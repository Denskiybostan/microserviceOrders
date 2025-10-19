package com.example.shipping.DTO;

import java.time.LocalDateTime;

public class PayedOrder {
    private String orderId;
    private LocalDateTime dateTime;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}
