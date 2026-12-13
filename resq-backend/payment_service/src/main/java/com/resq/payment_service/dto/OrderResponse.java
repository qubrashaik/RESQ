package com.resq.payment_service.dto;

import lombok.Getter;
import lombok.Setter;

public class OrderResponse {

    @Getter
    @Setter
    private Integer id;
    private Integer userId;
    private String productName;
    private Integer quantity;
    private Double price;

    private String status;

    public OrderResponse() {
    }

    public double getPrice() {
        return  price;
    }

    public double getQuantity() {
        return quantity;
    }

    // Getters and setters
}