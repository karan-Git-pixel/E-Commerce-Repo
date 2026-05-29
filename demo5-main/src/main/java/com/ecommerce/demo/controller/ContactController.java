package com.ecommerce.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.demo.model.ContactMessage;
import com.ecommerce.demo.service.ContactService;

@RestController
@RequestMapping("/api")   // 🔥 IMPORTANT (fixes your issue)
public class ContactController {

    @Autowired
    private ContactService contactService;

    // ✅ Save message from Contact Page
    @PostMapping("/contact")
    public String saveMessage(@RequestBody ContactMessage message) {
        contactService.saveMessage(message);
        return "Message Saved Successfully";
    }

    // ✅ Fetch all messages for Admin Dashboard
    @GetMapping("/messages")
    public List<ContactMessage> getAllMessages() {
        return contactService.getAllMessages();
    }
    
    @DeleteMapping("/messages")
    public String clearMessages() {
        contactService.clearAllMessages();
        return "Deleted";
    }
}