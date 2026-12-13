package com.resq.payment_service.client;

import com.resq.payment_service.dto.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
@FeignClient(name = "order-service", url = "http://localhost:8082")
public interface OrderClient {

    @GetMapping("/api/orders/{id}")
    OrderResponse getOrderById(@PathVariable("id") int id);
    @PutMapping("/api/orders/{id}/status")
    OrderResponse updateOrderStatus(
            @PathVariable("id") int id,
            @RequestParam("status") String status
    );


}