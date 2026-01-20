package com.example.ecommerce.service;

import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    public CartItem addToCart(String userId, String productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStock() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }
        CartItem existingItem = cartRepository.findByUserIdAndProductId(userId, productId)
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            return cartRepository.save(existingItem);
        } else {
            CartItem newItem = new CartItem(userId, productId, quantity);
            return cartRepository.save(newItem);
        }
    }

    public List<Map<String, Object>> getUserCart(String userId) {
        List<CartItem> items = cartRepository.findByUserId(userId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (CartItem item : items) {
            Product product = productRepository.findById(item.getProductId()).orElse(null);
            if (product != null) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", item.getId());
                map.put("productId", item.getProductId());
                map.put("quantity", item.getQuantity());
                map.put("product", product);
                result.add(map);
            }
        }
        return result;
    }

    public void clearCart(String userId) {
        cartRepository.deleteByUserId(userId);
    }
}
