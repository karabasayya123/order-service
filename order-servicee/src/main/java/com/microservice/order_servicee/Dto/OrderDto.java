package com.microservice.order_servicee.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OrderDto {

    private Long id;
    private Long productId;
    private int quantity;
    private double totalPrice;
    @JsonProperty("userId")
    private Long userId; // ✅ lowercase u

    // ------------ Getters & Setters ------------

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}
