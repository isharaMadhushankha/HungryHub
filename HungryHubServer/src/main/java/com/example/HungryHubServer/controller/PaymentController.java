package com.example.HungryHubServer.controller;

import com.example.HungryHubServer.model.Payment;
import com.example.HungryHubServer.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // POST /api/payments/cash
    // Body: { "orderId": "..." }
    @PostMapping("/cash")
    public ResponseEntity<Map<String, Object>> payCash(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(
            paymentService.processCashPayment(body.get("orderId"))
        );
    }

    // POST /api/payments/card
    // Body: { "orderId":"...", "cardNumber":"...", "cardHolderName":"...", "expiryDate":"...", "cvv":"..." }
    @PostMapping("/card")
    public ResponseEntity<Map<String, Object>> payCard(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(
            paymentService.processCardPayment(
                body.get("orderId"),
                body.get("cardNumber"),
                body.get("cardHolderName"),
                body.get("expiryDate"),
                body.get("cvv")
            )
        );
    }

    // POST /api/payments/online
    // Body: { "orderId":"...", "provider":"PayPal" }
    @PostMapping("/online")
    public ResponseEntity<Map<String, Object>> payOnline(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(
            paymentService.processOnlinePayment(
                body.get("orderId"),
                body.get("provider")
            )
        );
    }

    // PATCH /api/payments/confirm-cash/{orderId}
    @PatchMapping("/confirm-cash/{orderId}")
    public ResponseEntity<Map<String, Object>> confirmCash(@PathVariable String orderId) {
        return ResponseEntity.ok(paymentService.confirmCashPayment(orderId));
    }

    // POST /api/payments/refund/{orderId}
    @PostMapping("/refund/{orderId}")
    public ResponseEntity<Map<String, Object>> refund(@PathVariable String orderId) {
        return ResponseEntity.ok(paymentService.refundPayment(orderId));
    }

    // GET /api/payments/order/{orderId}
    @GetMapping("/order/{orderId}")
    public Payment getByOrder(@PathVariable String orderId) {
        return paymentService.getByOrderId(orderId);
    }

    // GET /api/payments/user/{userId}
    @GetMapping("/user/{userId}")
    public List<Payment> getByUser(@PathVariable String userId) {
        return paymentService.getByUserId(userId);
    }

    // GET /api/payments/{id}
    @GetMapping("/{id}")
    public Payment getById(@PathVariable String id) {
        return paymentService.getById(id);
    }
}
