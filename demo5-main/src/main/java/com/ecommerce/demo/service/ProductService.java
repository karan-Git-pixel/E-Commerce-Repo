package com.ecommerce.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.ecommerce.demo.model.Product;
import com.ecommerce.demo.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public String updatePrice(Product updated) {

        Product product = repo.findByName(updated.getName());

        if (product != null) {
            product.setPrice(updated.getPrice());
            repo.save(product);
            return "Price updated";
        }

        return "Product not found";
    }
}