package com.ecommerce.demo.repository;

import java.util.List;   // 🔥 ADD THIS

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecommerce.demo.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findByName(String name);

    
    List<Product> findByActiveTrue();
}