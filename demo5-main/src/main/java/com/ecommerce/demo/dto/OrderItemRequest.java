package com.ecommerce.demo.dto;

public class OrderItemRequest {

    private String productName;
    private int quantity;
    private double price;
    private String imagePath;

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // ✅ NEW GETTER
    public String getImagePath() {
        return imagePath;
    }

    // ✅ NEW SETTER
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
}