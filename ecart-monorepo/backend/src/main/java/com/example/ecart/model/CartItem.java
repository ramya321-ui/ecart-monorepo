package com.example.ecart.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CartItem {
    @NotBlank
    private String productId;
    @Min(1)
    private int quantity;

    public CartItem() {}

    public CartItem(String productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
