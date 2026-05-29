package com.ecommerce.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

import com.ecommerce.demo.model.CartItem;

public interface CartRepository extends JpaRepository<CartItem, Long> {
}