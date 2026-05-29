package com.ecommerce.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.beans.factory.annotation.Autowired;

import com.ecommerce.demo.model.Admin;
import com.ecommerce.demo.model.Product;                     
import com.ecommerce.demo.repository.AdminRepository;
import com.ecommerce.demo.repository.ProductRepository;  

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/api")
public class AdminController {

    private final AdminRepository adminRepository;

    @Autowired
    private ProductRepository productRepository;              

    public AdminController(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    // =========================
    // ✅ ADMIN LOGIN
    // =========================
    @PostMapping("/admin")
    @ResponseBody
    public ResponseEntity<String> login(
            @RequestParam String username,
            @RequestParam String password) {

        Admin admin = adminRepository.findByUsernameAndPassword(username, password);

        if (admin != null) {
            return ResponseEntity.ok("success");
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }

    // =========================
    // ✅ ADMIN ORDERS PAGE
    // =========================
    @GetMapping("/admin-orders")
    public String adminOrdersPage() {
        return "admin-orders";
    }

    // =========================
    // ✅ CUSTOMIZE PAGE (ALL PRODUCTS)
    // =========================
    @GetMapping("/admin-customize")
    public String customizePage(Model model) {
        model.addAttribute("items", productRepository.findAll());   // ✅ FIXED
        return "admin-customize";
    }

    // =========================
    // ✅ UPDATE PRODUCT
    // =========================
    @PostMapping("/update-item")
    @ResponseBody
    public ResponseEntity<String> updateItem(
            @RequestParam Long id,
            @RequestParam String name,
            @RequestParam double price,
            @RequestParam String imagePath,
            @RequestParam String description) {

        try {
            Product existing = productRepository.findById(id).orElseThrow();

            existing.setName(name);
            existing.setPrice(price);
            existing.setImagePath(imagePath);
            existing.setDescription(description);

            productRepository.save(existing);

            return ResponseEntity.ok("success");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("error");
        }
    }
    
    @PostMapping("/add-product")
    @ResponseBody
    public ResponseEntity<String> addProduct(
            @RequestParam String name,
            @RequestParam double price,
            @RequestParam String category,
            @RequestParam(required = false) String description,
            @RequestParam("image") MultipartFile image) {

        try {
            // ✅ folder
            String uploadDir = "uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            // ✅ unique filename
            String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();

            Path filePath = Paths.get(uploadDir + fileName);
            Files.write(filePath, image.getBytes());

            // ✅ SAVE PRODUCT
            Product p = new Product();
            p.setName(name);
            p.setPrice(price);
            p.setCategory(category);
            p.setDescription(description);

            // 🔥 VERY IMPORTANT
            p.setImagePath("/uploads/" + fileName);
            p.setActive(false);

            productRepository.save(p);

            return ResponseEntity.ok("Product added");

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error");
        }
    }
    @GetMapping("/add-product-page")
    public String addProductPage() {
        return "add-product"; 
    }
    
    
}