package com.ecommerce.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller   // ✅ IMPORTANT
public class PageController {

    @GetMapping("/customize")
    public String customizePage() {
        return "customize";
    }
}