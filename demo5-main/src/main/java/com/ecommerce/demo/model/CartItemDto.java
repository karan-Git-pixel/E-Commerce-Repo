package com.ecommerce.demo.model;

import jakarta.validation.constraints.NotEmpty;

public class CartItemDto {

    @NotEmpty
    private String title;

    
    private double price;

    @NotEmpty
    private String imagePath;

    // ✅ ADD THIS
    private int quantity;

    // Getters & Setters

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    // ✅ NEW
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}