package com.example.orders.model;

import java.math.BigDecimal;

public class Orders {
    private String id;
    private String product;
    private BigDecimal price;
    private int quantity;
    private String status;

    public Orders(String id, int quantity, String product, BigDecimal price, String status) {
        this.id = id;
        this.quantity = quantity;
        this.product = product;
        this.price = price;
        this.status = status;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }
}
