package com.example.HungryHubServer.service;

import com.example.HungryHubServer.model.Order;
import com.example.HungryHubServer.model.Payment;
import com.example.HungryHubServer.repository.OrderRepository;
import com.example.HungryHubServer.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    // ═══════════════════════════════
    //  Process Cash Payment
    // ═══════════════════════════════
    public Map<String, Object> processCashPayment(String orderId) {
        Map<String, Object> response = new HashMap<>();

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Create payment record
        Payment payment = new Payment(orderId, order.getUserId(), order.getTotalPrice(), "CASH");
        payment.setTransactionId("CASH-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        payment.setStatus("PENDING");   // Cash is paid on delivery
        payment = paymentRepository.save(payment);

        // Update order
        order.setPaymentMethod("CASH");
        order.setPaymentStatus("PENDING");
        order.setTransactionId(payment.getTransactionId());
        orderRepository.save(order);

        response.put("success", true);
        response.put("message", "Order placed. Pay cash on delivery.");
        response.put("payment", payment);
        response.put("order", order);
        return response;
    }

    // ═══════════════════════════════
    //  Process Card Payment
    // ═══════════════════════════════
    public Map<String, Object> processCardPayment(String orderId, String cardNumber,
                                                    String cardHolderName, String expiryDate,
                                                    String cvv) {
        Map<String, Object> response = new HashMap<>();

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // ── Validate card ──
        String cleanCard = cardNumber.replaceAll("\\s+", "");

        if (cleanCard.length() < 13 || cleanCard.length() > 19) {
            response.put("success", false);
            response.put("message", "Invalid card number");
            return response;
        }

        if (cvv == null || cvv.length() < 3 || cvv.length() > 4) {
            response.put("success", false);
            response.put("message", "Invalid CVV");
            return response;
        }

        if (cardHolderName == null || cardHolderName.trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "Card holder name is required");
            return response;
        }

        // ── Detect card type ──
        String cardType = detectCardType(cleanCard);

        // ── Simulate payment processing ──
        // In production: integrate Stripe, PayPal, etc.
        boolean paymentSuccess = simulatePayment(cleanCard);

        Payment payment = new Payment(orderId, order.getUserId(), order.getTotalPrice(), "CARD");
        payment.setCardLastFour(cleanCard.substring(cleanCard.length() - 4));
        payment.setCardHolderName(cardHolderName);
        payment.setCardType(cardType);
        payment.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());

        if (paymentSuccess) {
            payment.setStatus("PAID");
            payment.setUpdatedAt(LocalDateTime.now());
            payment = paymentRepository.save(payment);

            // Update order
            order.setPaymentMethod("CARD");
            order.setPaymentStatus("PAID");
            order.setCardLastFour(payment.getCardLastFour());
            order.setCardHolderName(cardHolderName);
            order.setTransactionId(payment.getTransactionId());
            order.setPaidAt(LocalDateTime.now());
            orderRepository.save(order);

            response.put("success", true);
            response.put("message", "Payment successful!");
            response.put("payment", payment);
            response.put("order", order);
        } else {
            payment.setStatus("FAILED");
            payment.setFailureReason("Card declined. Please try another card.");
            payment.setUpdatedAt(LocalDateTime.now());
            paymentRepository.save(payment);

            response.put("success", false);
            response.put("message", "Payment failed. Card was declined.");
            response.put("payment", payment);
        }

        return response;
    }

    // ═══════════════════════════════
    //  Process Online Payment
    // ═══════════════════════════════
    public Map<String, Object> processOnlinePayment(String orderId, String provider) {
        Map<String, Object> response = new HashMap<>();

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        Payment payment = new Payment(orderId, order.getUserId(), order.getTotalPrice(), "ONLINE");
        payment.setTransactionId("ONL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        payment.setCardType(provider);  // PayPal, Google Pay, etc.
        payment.setStatus("PAID");
        payment.setUpdatedAt(LocalDateTime.now());
        payment = paymentRepository.save(payment);

        // Update order
        order.setPaymentMethod("ONLINE");
        order.setPaymentStatus("PAID");
        order.setTransactionId(payment.getTransactionId());
        order.setPaidAt(LocalDateTime.now());
        orderRepository.save(order);

        response.put("success", true);
        response.put("message", "Online payment successful via " + provider);
        response.put("payment", payment);
        response.put("order", order);
        return response;
    }

    // ═══════════════════════════════
    //  Confirm Cash Payment (delivery)
    // ═══════════════════════════════
    public Map<String, Object> confirmCashPayment(String orderId) {
        Map<String, Object> response = new HashMap<>();

        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found for this order"));

        payment.setStatus("PAID");
        payment.setUpdatedAt(LocalDateTime.now());
        paymentRepository.save(payment);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setPaymentStatus("PAID");
        order.setPaidAt(LocalDateTime.now());
        orderRepository.save(order);

        response.put("success", true);
        response.put("message", "Cash payment confirmed");
        response.put("payment", payment);
        return response;
    }

    // ═══════════════════════════════
    //  Refund Payment
    // ═══════════════════════════════
    public Map<String, Object> refundPayment(String orderId) {
        Map<String, Object> response = new HashMap<>();

        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (!"PAID".equals(payment.getStatus())) {
            response.put("success", false);
            response.put("message", "Only paid orders can be refunded");
            return response;
        }

        payment.setStatus("REFUNDED");
        payment.setUpdatedAt(LocalDateTime.now());
        paymentRepository.save(payment);

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setPaymentStatus("REFUNDED");
        order.setStatus("CANCELLED");
        order.setUpdatedAt(LocalDateTime.now());
        orderRepository.save(order);

        response.put("success", true);
        response.put("message", "Refund processed successfully");
        response.put("payment", payment);
        return response;
    }

    // ═══════════════════════════════
    //  Get payment info
    // ═══════════════════════════════
    public Payment getByOrderId(String orderId) {
        return paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public List<Payment> getByUserId(String userId) {
        return paymentRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public Payment getById(String id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    // ═══════════════════════════════
    //  Helper — Detect card type
    // ═══════════════════════════════
    private String detectCardType(String cardNumber) {
        if (cardNumber.startsWith("4")) return "VISA";
        if (cardNumber.startsWith("5")) return "MASTERCARD";
        if (cardNumber.startsWith("37") || cardNumber.startsWith("34")) return "AMEX";
        if (cardNumber.startsWith("6")) return "DISCOVER";
        return "UNKNOWN";
    }

    // ═══════════════════════════════
    //  Helper — Simulate payment
    //  In production: replace with real gateway
    // ═══════════════════════════════
    private boolean simulatePayment(String cardNumber) {
        // Card ending in 0000 = declined (for testing)
        if (cardNumber.endsWith("0000")) return false;
        // Everything else = approved
        return true;
    }
}
