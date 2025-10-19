package com.example.shipping.model;

import java.time.LocalDateTime;

public class Shipping {
    private String id;
    private LocalDateTime dateTime;
    private String status;

    public Shipping(String id, String status, LocalDateTime dateTime) {
        this.id = id;
        this.status = status;
        this.dateTime = dateTime;
    }

    public Shipping() {

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}
