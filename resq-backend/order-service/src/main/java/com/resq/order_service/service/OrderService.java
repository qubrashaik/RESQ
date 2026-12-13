package com.resq.order_service.service;

import com.resq.order_service.client.UserClient;
import com.resq.order_service.dto.UserResponse;
import com.resq.order_service.model.Order;
import com.resq.order_service.repository.OrderRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import feign.FeignException;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;

    public OrderService(
            OrderRepository orderRepository,
            UserClient userClient) {

        this.orderRepository = orderRepository;
        this.userClient = userClient;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Integer id) {
        return orderRepository.findById(id).orElse(null);
    }

    private void validateUser(Integer userId) {

        try {
            UserResponse user = userClient.getUserById(userId);

            if (user == null) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "User does not exist"
                );
            }

        } catch (FeignException.NotFound ex) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "User with ID " + userId + " does not exist"
            );
        }
    }

    public Order addOrder(Order order) {

        validateUser(order.getUserId());

        return orderRepository.save(order);
    }

    public Order updateOrder(Integer id, Order updatedOrder) {

        Order existingOrder =
                orderRepository.findById(id).orElse(null);

        if (existingOrder == null) {
            return null;
        }

        validateUser(updatedOrder.getUserId());

        existingOrder.setUserId(updatedOrder.getUserId());
        existingOrder.setProductName(updatedOrder.getProductName());
        existingOrder.setQuantity(updatedOrder.getQuantity());
        existingOrder.setPrice(updatedOrder.getPrice());
        existingOrder.setStatus(updatedOrder.getStatus());

        return orderRepository.save(existingOrder);
    }
    public Order updateOrderStatus(Integer id, String status) {

        Order existingOrder =
                orderRepository.findById(id).orElse(null);

        if (existingOrder == null) {
            return null;
        }

        existingOrder.setStatus(status);

        return orderRepository.save(existingOrder);
    }

    public boolean deleteOrder(Integer id) {

        if (!orderRepository.existsById(id)) {
            return false;
        }

        orderRepository.deleteById(id);
        return true;
    }
}