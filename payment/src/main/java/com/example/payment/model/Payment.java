package com.example.payment.model;

public class Payment {
    private String id;
    private int amount;
    private String status;

    public Payment(String id, String status, int amount) {
        this.id = id;
        this.status = status;
        this.amount = amount;
    }

    public Payment() {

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

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

}
