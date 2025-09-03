package com.example.ecart.service;

import com.example.ecart.model.CartItem;
import com.example.ecart.model.Order;
import com.example.ecart.model.Product;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class StoreService {
    private final Map<String, Product> products = new LinkedHashMap<>();
    private final Map<String, List<CartItem>> carts = new ConcurrentHashMap<>();
    private final Random rnd = new Random();

    public StoreService() {
        // Seed sample products
        products.put("p1", new Product("p1","Java Mug","Ceramic mug for devs","/images/java-mug.png",299.0));
        products.put("p2", new Product("p2","Keyboard","Compact mechanical keyboard","/images/keyboard.png",3499.0));
        products.put("p3", new Product("p3","Headphones","Noise-cancelling over-ear","/images/headphones.png",5999.0));
    }

    public Collection<Product> listProducts() {
        return products.values();
    }

    public String ensureCart(String maybeCartId) {
        if (maybeCartId != null && carts.containsKey(maybeCartId)) return maybeCartId;
        String id = "c" + Math.abs(rnd.nextInt());
        carts.put(id, new ArrayList<>());
        return id;
    }

    public List<CartItem> getCart(String cartId) {
        return carts.getOrDefault(cartId, new ArrayList<>());
    }

    public List<CartItem> addToCart(String cartId, CartItem item) {
        List<CartItem> list = carts.computeIfAbsent(cartId, k -> new ArrayList<>());
        Optional<CartItem> existing = list.stream().filter(ci -> ci.getProductId().equals(item.getProductId())).findFirst();
        if (existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + item.getQuantity());
        } else {
            list.add(item);
        }
        return list;
    }

    public List<CartItem> updateCart(String cartId, CartItem item) {
        List<CartItem> list = carts.computeIfAbsent(cartId, k -> new ArrayList<>());
        list.removeIf(ci -> ci.getProductId().equals(item.getProductId()));
        if (item.getQuantity() > 0) list.add(item);
        return list;
    }

    public double cartTotal(String cartId) {
        return getCart(cartId).stream().mapToDouble(ci -> {
            Product p = products.get(ci.getProductId());
            return (p != null ? p.getPrice() : 0) * ci.getQuantity();
        }).sum();
    }

    public Order checkout(String cartId) {
        List<CartItem> items = new ArrayList<>(getCart(cartId));
        double total = cartTotal(cartId);
        Order order = new Order(UUID.randomUUID().toString(), cartId, total, items);
        carts.put(cartId, new ArrayList<>()); // clear cart
        return order;
    }
}
