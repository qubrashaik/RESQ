package com.resq.payment_service.repository;

import com.resq.payment_service.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Integer> {
    boolean existsByOrderId(int orderId);
}