package com.example.ecommerce.model;

public class CartItem {
    private String id;
    private String userId;
    private String productId;
    private Integer quantity;

    // Transient field to hold product details if needed in response, but simplified
    // for now
    // logic usually handles fetching product details.
    // The requirement says GET /api/cart/ returns product details inside, so we
    // might need a DTO or populate this differently.
    // For the entity, we just store IDs usually.

    public CartItem() {
    }

    public CartItem(String userId, String productId, Integer quantity) {
        this.userId = userId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
