package com.ecommerce.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.demo.model.User;
import com.ecommerce.demo.dto.OrderRequest;
import com.ecommerce.demo.model.Order;
import com.ecommerce.demo.service.OrderService;

import jakarta.servlet.http.HttpSession;
import com.ecommerce.demo.repository.OrderRepository;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:8000", allowCredentials = "true") // ✅ IMPORTANT
public class OrderController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderRepository orderRepository;

    // ===============================
    // ✅ PLACE ORDER
    // ===============================
    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(@RequestBody OrderRequest request,
                                        HttpSession session) {

        // 🔍 DEBUG
        System.out.println("SESSION ID: " + session.getId());

        User user = (User) session.getAttribute("user");

        // ❌ If not logged in
        if (user == null) {
            System.out.println("❌ No user in session");
            return ResponseEntity.status(401).body("User not logged in");
        }

        // ✅ Debug logs
        System.out.println("✅ USER: " + user.getUsername());
        System.out.println("✅ ADDRESS: " + request.getAddress());
        System.out.println("✅ ITEMS: " + request.getItems());

        Order savedOrder = orderService.placeOrder(request, user);

        return ResponseEntity.ok(savedOrder);
    }

    // ===============================
    // ✅ ADMIN - GET ALL ORDERS
    // ===============================
    @GetMapping("/all")
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByCreatedAtDesc();
    }

    // ===============================
    // ✅ ADMIN - ACCEPT ORDER
    // ===============================
    @PostMapping("/accept/{id}")
    public ResponseEntity<?> acceptOrder(@PathVariable Long id) {

        boolean updated = orderService.acceptOrder(id);

        if (!updated) {
            return ResponseEntity.status(404).body("Order not found");
        }

        return ResponseEntity.ok("Order accepted");
    }

    // ===============================
    // ✅ USER ORDERS
    // ===============================
    @GetMapping("/my-orders")
    public ResponseEntity<?> getMyOrders(HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return ResponseEntity.status(401).body("User not logged in");
        }

        List<Order> orders = orderService.getOrdersByUserId(user.getId());

        return ResponseEntity.ok(orders);
    }
    
}