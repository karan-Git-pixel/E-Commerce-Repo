package com.ecommerce.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {

    @GetMapping("/")
    public String home() {
        return "welcompage";
    }

    @GetMapping("/login")
    public String login() {
        return "redirect:/";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/newpage")
    public String newPage() {
        return "newpage";
    }

    @GetMapping("/cart")
    public String cart() {
        return "cart";
    }

    @GetMapping("/paymentsuccess")
    public String paymentSuccess() {
        return "paymentSuccess";
    }

    @GetMapping("/contributors")
    public String contributors() {
        return "contributors";
    }

    @GetMapping("/admin")
    public String admin() {
        return "admin";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }

    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/product")
    public String product() {
        return "products";
    }
    @GetMapping("/orders")
    public String ordersPage() {
        return "myorders"; 
    }
}