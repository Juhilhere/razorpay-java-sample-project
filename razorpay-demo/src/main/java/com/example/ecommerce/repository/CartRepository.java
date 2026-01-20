package com.example.ecommerce.repository;

import com.example.ecommerce.model.CartItem;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;

@Repository
public class CartRepository {
    private final Map<String, CartItem> store = new HashMap<>();

    public List<CartItem> findByUserId(String userId) {
        return store.values().stream()
                .filter(item -> item.getUserId().equals(userId))
                .collect(Collectors.toList());
    }

    public void deleteByUserId(String userId) {
        List<String> idsToRemove = store.values().stream()
                .filter(item -> item.getUserId().equals(userId))
                .map(CartItem::getId)
                .collect(Collectors.toList());
        idsToRemove.forEach(store::remove);
    }

    public Optional<CartItem> findByUserIdAndProductId(String userId, String productId) {
        return store.values().stream()
                .filter(item -> item.getUserId().equals(userId) && item.getProductId().equals(productId))
                .findFirst();
    }

    public CartItem save(CartItem cartItem) {
        if (cartItem.getId() == null) {
            cartItem.setId(UUID.randomUUID().toString());
        }
        store.put(cartItem.getId(), cartItem);
        return cartItem;
    }

    public void deleteById(String id) {
        store.remove(id);
    }
}
