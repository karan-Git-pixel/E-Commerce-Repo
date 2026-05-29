package com.ecommerce.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.ecommerce.demo.model.Product;
import com.ecommerce.demo.repository.ProductRepository;

@RestController
@CrossOrigin
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    // ✅ USER PAGE → only active products
    @GetMapping
    public List<Product> getActiveProducts() {
        return repo.findByActiveTrue();
    }

    // ✅ ADMIN PAGE → all products
    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // ✅ ADD TO SHOP (activate)
    @PutMapping("/add/{id}")
    public void addToShop(@PathVariable Long id) {
        Product p = repo.findById(id).orElseThrow();
        p.setActive(true);
        repo.save(p);
    }

    // ✅ REMOVE FROM SHOP (deactivate)
    @PutMapping("/remove/{id}")
    public void removeFromShop(@PathVariable Long id) {
        Product p = repo.findById(id).orElseThrow();
        p.setActive(false);
        repo.save(p);
    }
}