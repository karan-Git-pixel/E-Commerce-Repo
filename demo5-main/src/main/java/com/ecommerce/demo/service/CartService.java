package com.ecommerce.demo.service;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.demo.model.CartItem;
import com.ecommerce.demo.model.CartItemDto;
import com.ecommerce.demo.repository.CartRepository;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    public void saveItem(CartItemDto cartItemDto) {
        CartItem cartItem = new CartItem();

        cartItem.setTitle(cartItemDto.getTitle());
        cartItem.setPrice(cartItemDto.getPrice());
        cartItem.setImagePath(cartItemDto.getImagePath());

        cartItem.setQuantity(cartItemDto.getQuantity() == 0 ? 1 : cartItemDto.getQuantity());

        cartRepository.save(cartItem);
    }
    
    public List<CartItem> getAllCartItems() {
        return cartRepository.findAll();
    }
    
    public void deleteCartItem(Long id) {
        cartRepository.deleteById(id);
    }
    
    public void clearCart() {
    	cartRepository.deleteAll();  // Delete all items from the cart
    }
    public Map<String, Object> applyCoupon(String code) {
        Map<String, Object> response = new HashMap<>();

        if ("SAVE10".equalsIgnoreCase(code)) {
            response.put("valid", true);
            response.put("discount", 10.0);
        } 
        else if ("SAVE50".equalsIgnoreCase(code)) {
            response.put("valid", true);
            response.put("discount", 50.0);
        } 
        else if ("SAVE30".equalsIgnoreCase(code)) {
            response.put("valid", true);
            response.put("discount", 30.0);
        }
        else if ("SAVE40".equalsIgnoreCase(code)) {
            response.put("valid", true);
            response.put("discount", 40.0);
        }
        else {
            response.put("valid", false);
            response.put("discount", 0.0);
        }

        return response;
    }
    public void updateQuantity(Long id, int quantity) {
        CartItem item = cartRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setQuantity(quantity);
        cartRepository.save(item);
    }
}