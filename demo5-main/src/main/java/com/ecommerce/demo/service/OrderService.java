package com.ecommerce.demo.service;

import com.ecommerce.demo.dto.*;
import com.ecommerce.demo.model.*;
import com.ecommerce.demo.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    // ===============================
    // ✅ PLACE ORDER (FIXED)
    // ===============================
    public Order placeOrder(OrderRequest request, User user) {

        Order order = new Order();

        order.setUserId(user.getId());
        order.setUsername(user.getUsername());
        order.setAddress(request.getAddress());
        order.setStatus("PENDING");
        order.setCreatedAt(LocalDateTime.now());

        List<OrderItem> itemList = new ArrayList<>();

        // 🔥 Still store items (for display)
        for (OrderItemRequest itemReq : request.getItems()) {

            OrderItem item = new OrderItem();

            item.setProductName(itemReq.getProductName());
            item.setQuantity(itemReq.getQuantity());
            item.setPrice(itemReq.getPrice());

            // 🔥 ADD THIS LINE
            item.setImagePath(itemReq.getImagePath());

            item.setOrder(order);
            itemList.add(item);
        }

        order.setItems(itemList);

       
        order.setTotalPrice(request.getTotalAmount());

        return orderRepository.save(order);
    }

    // ===============================
    // ✅ GET ALL ORDERS (ADMIN)
    // ===============================
    public List<Order> getOrders() {
        return orderRepository.findAll();
    }

    // ===============================
    // ✅ GET USER ORDERS
    // ===============================
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    // ===============================
    // ✅ ACCEPT ORDER (ADMIN)
    // ===============================
    public boolean acceptOrder(Long id) {

        Order order = orderRepository.findById(id).orElse(null);

        if (order == null) return false;

        order.setStatus("ACCEPTED");
        orderRepository.save(order);

        return true;
    }
}