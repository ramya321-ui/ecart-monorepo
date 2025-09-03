package com.example.ecart.controller;

import com.example.ecart.model.Product;
import com.example.ecart.service.StoreService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {
    private final StoreService store;

    public ProductController(StoreService store) { this.store = store; }

    @GetMapping
    public Collection<Product> all() {
        return store.listProducts();
    }
}
