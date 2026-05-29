package com.ecommerce.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.demo.model.ContactMessage;
import com.ecommerce.demo.repository.ContactRepository;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    // ✅ Save message
    public void saveMessage(ContactMessage message) {
        contactRepository.save(message);
    }

    // ✅ Get all messages
    public List<ContactMessage> getAllMessages() {
        return contactRepository.findAll();
    }
    
    public void clearAllMessages() {
        contactRepository.deleteAll();
    }
}