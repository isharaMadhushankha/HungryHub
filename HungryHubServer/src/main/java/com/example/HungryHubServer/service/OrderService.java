package com.example.HungryHubServer.service;

import com.example.HungryHubServer.model.Order;
import com.example.HungryHubServer.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    // Place order — now sets payment fields
    public Order place(Order order) {
        order.setStatus("PLACED");
        order.setCreatedAt(LocalDateTime.now());

        // Default payment info if not provided
        if (order.getPaymentMethod() == null) {
            order.setPaymentMethod("CASH");
        }
        if (order.getPaymentStatus() == null) {
            order.setPaymentStatus("PENDING");
        }

        return orderRepository.save(order);
    }

    public List<Order> getByUser(String userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public Order getById(String id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public List<Order> getByRestaurant(String restaurantId) {
        return orderRepository.findByRestaurantId(restaurantId);
    }

    public List<Order> getByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    public Order updateStatus(String id, String status) {
        Order order = getById(id);
        order.setStatus(status);
        order.setUpdatedAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public Order cancel(String id) {
        return updateStatus(id, "CANCELLED");
    }

    public void delete(String id) {
        orderRepository.deleteById(id);
    }
}
