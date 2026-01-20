package com.example.ecommerce.repository;

import com.example.ecommerce.model.OrderItem;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class OrderItemRepository {
    private final Map<String, OrderItem> store = new HashMap<>();

    public List<OrderItem> findByOrderId(String orderId) {
        return store.values().stream()
                .filter(item -> item.getOrderId().equals(orderId))
                .collect(Collectors.toList());
    }

    public OrderItem save(OrderItem orderItem) {
        if (orderItem.getId() == null) {
            orderItem.setId(UUID.randomUUID().toString());
        }
        store.put(orderItem.getId(), orderItem);
        return orderItem;
    }

    public Optional<OrderItem> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }
}
