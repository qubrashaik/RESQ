package com.resq.payment_service.service;

import com.resq.payment_service.client.OrderClient;
import com.resq.payment_service.dto.OrderResponse;
import com.resq.payment_service.model.Payment;
import com.resq.payment_service.repository.PaymentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderClient orderClient;

    public PaymentService(PaymentRepository paymentRepository,
                          OrderClient orderClient) {
        this.paymentRepository = paymentRepository;
        this.orderClient = orderClient;
    }



    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Payment getPaymentById(int id) {
        return paymentRepository.findById(id).orElse(null);
    }
    public Payment createPayment(Payment payment) {
        if (paymentRepository.existsByOrderId(payment.getOrderId())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Payment already exists for this order"
            );
        }
        OrderResponse order =
                orderClient.getOrderById(payment.getOrderId());

        if (order == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Order not found");
        }

        double expectedAmount =
                order.getPrice() * order.getQuantity();

        if (payment.getAmount() != expectedAmount) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid payment amount. Expected: " + expectedAmount);
        }

        payment.setStatus("SUCCESS");

        Payment savedPayment = paymentRepository.save(payment);

        // Update Order Service after successful payment
        orderClient.updateOrderStatus(
                payment.getOrderId(), "PAID");
        System.out.println("Order status updated to PAID!");

        return savedPayment;
    }
}