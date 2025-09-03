package com.example.ecart.controller;

import com.example.ecart.model.CartItem;
import com.example.ecart.service.StoreService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {
    private final StoreService store;

    public CartController(StoreService store) { this.store = store; }

    @PostMapping("/ensure")
    public Map<String,String> ensureCart(@RequestBody(required = false) Map<String,String> payload) {
        String id = store.ensureCart(payload != null ? payload.get("cartId") : null);
        return Map.of("cartId", id);
    }

    @GetMapping("/{cartId}")
    public List<CartItem> get(@PathVariable String cartId) {
        return store.getCart(cartId);
    }

    @PostMapping("/{cartId}/add")
    public List<CartItem> add(@PathVariable String cartId, @Valid @RequestBody CartItem item) {
        return store.addToCart(cartId, item);
    }

    @PostMapping("/{cartId}/update")
    public List<CartItem> update(@PathVariable String cartId, @Valid @RequestBody CartItem item) {
        return store.updateCart(cartId, item);
    }

    @GetMapping("/{cartId}/total")
    public Map<String, Double> total(@PathVariable String cartId) {
        return Map.of("total", store.cartTotal(cartId));
    }
}
