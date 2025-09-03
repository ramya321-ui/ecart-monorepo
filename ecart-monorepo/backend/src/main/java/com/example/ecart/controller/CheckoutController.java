package com.example.ecart.controller;

import com.example.ecart.model.Order;
import com.example.ecart.service.StoreService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkout")
@CrossOrigin(origins = "*")
public class CheckoutController {
    private final StoreService store;

    public CheckoutController(StoreService store) { this.store = store; }

    @PostMapping("/{cartId}")
    public Order checkout(@PathVariable String cartId) {
        return store.checkout(cartId);
    }
}
