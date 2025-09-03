package com.example.ecart.model;

import java.util.List;

public class Order {
    private String orderId;
    private String cartId;
    private double total;
    private List<CartItem> items;

    public Order() {}

    public Order(String orderId, String cartId, double total, List<CartItem> items) {
        this.orderId = orderId;
        this.cartId = cartId;
        this.total = total;
        this.items = items;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public String getCartId() { return cartId; }
    public void setCartId(String cartId) { this.cartId = cartId; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
}
