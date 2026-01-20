package com.example.ecommerce.repository;

import com.example.ecommerce.model.Payment;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PaymentRepository {
    private final Map<String, Payment> store = new HashMap<>();

    public Payment findByPaymentId(String paymentId) {
        return store.values().stream()
                .filter(p -> paymentId.equals(p.getPaymentId()))
                .findFirst()
                .orElse(null);
    }

    public Payment findByOrderId(String orderId) {
        return store.values().stream()
                .filter(p -> orderId.equals(p.getOrderId()))
                .findFirst()
                .orElse(null);
    }

    public Payment save(Payment payment) {
        if (payment.getId() == null) {
            payment.setId(UUID.randomUUID().toString());
        }
        store.put(payment.getId(), payment);
        return payment;
    }

    public Optional<Payment> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }
}
