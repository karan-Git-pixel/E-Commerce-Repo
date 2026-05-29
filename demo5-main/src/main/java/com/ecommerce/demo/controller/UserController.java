package com.ecommerce.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.demo.model.User;
import com.ecommerce.demo.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:8000", allowCredentials = "true")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @CrossOrigin(origins = "http://localhost:8000", allowCredentials = "true")
    // =========================
    // ✅ REGISTER USER (UPDATED)
    // =========================
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user, HttpSession session) {

        User savedUser = userRepository.saveUser(user);

        session.setAttribute("user", savedUser);

        return ResponseEntity.ok(savedUser); // ✅ RETURN USER
    }

    // =========================
    // ✅ LOGIN USER (UPDATED)
    // =========================
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(
            @RequestParam String username,
            @RequestParam String password,
            HttpSession session) {

        User user = userRepository.findByUsernameAndPassword(username, password);

        if (user != null) {
            session.setAttribute("user", user);

            return ResponseEntity.ok(user); // ✅ RETURN USER OBJECT
        }

        return ResponseEntity.status(401).body("Invalid username or password");
    }

    // =========================
    // ✅ GET CURRENT USER (SESSION)
    // =========================
    @GetMapping("/user")
    public ResponseEntity<?> getSessionUser(HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return ResponseEntity.status(401).body("No user logged in");
        }

        return ResponseEntity.ok(user);
    }
}