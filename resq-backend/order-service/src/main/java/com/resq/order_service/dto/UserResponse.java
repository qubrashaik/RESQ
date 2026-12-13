package com.resq.order_service.dto;

public record UserResponse(
        Integer id,
        String name,
        String email
) {
}