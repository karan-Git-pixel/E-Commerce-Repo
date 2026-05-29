package com.ecommerce.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    //  Load payment page
    @GetMapping
    public String paymentPage(@RequestParam double amount, Model model) {
        model.addAttribute("amount", amount);
        return "paymentpage";
    }

    //  Process payment request (AJAX call)
    @ResponseBody
    @PostMapping("/process")
    public ResponseEntity<Map<String, String>> processPayment(@RequestBody Map<String, String> paymentDetails) {

        Map<String, String> response = new HashMap<>();

        String paymentMethod = paymentDetails.get("paymentMethod");

        if (paymentMethod == null || paymentMethod.isEmpty()) {
            response.put("message", "Payment method is missing.");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        try {
            if ("razorpay".equalsIgnoreCase(paymentMethod)) {
                return handleRazorpayPayment(paymentDetails);
            } else if ("cod".equalsIgnoreCase(paymentMethod)) {
                return handleCashOnDelivery();
            } else {
                response.put("message", "Invalid payment method!");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            response.put("message", "Error processing payment: " + e.getMessage());
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    //  Razorpay handling (NEED TO WORK ON IT)..!
    private ResponseEntity<Map<String, String>> handleRazorpayPayment(Map<String, String> paymentDetails) {

        Map<String, String> response = new HashMap<>();

        String razorpayPaymentId = paymentDetails.get("razorpayPaymentId");

        if (razorpayPaymentId == null || razorpayPaymentId.isEmpty()) {
            response.put("message", "Payment ID is missing.");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        boolean isVerified = verifyPaymentWithRazorpay(razorpayPaymentId);

        if (isVerified) {
            response.put("message", "Razorpay payment successful!");
            response.put("redirectUrl", "/payment/payment-success"); // ✅ ADD THIS
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            response.put("message", "Payment verification failed.");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }

    //  COD
    private ResponseEntity<Map<String, String>> handleCashOnDelivery() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "COD order placed successfully!");
        response.put("redirectUrl", "/paymentsuccess"); 
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //  Dummy verification (replace later)
    private boolean verifyPaymentWithRazorpay(String razorpayPaymentId) {
        return true;
    }

    //  NEW: Success page mapping
    @GetMapping("/payment-success")
    public String paymentSuccess(HttpServletRequest request) {

        String paymentId = request.getParameter("razorpay_payment_id");

        System.out.println("✅ Payment Successful: " + paymentId);

        return "paymentsuccess"; // your HTML file
    }
}