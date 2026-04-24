package com.example.HungryHubServer.controller;

import com.example.HungryHubServer.model.Order;
import com.example.HungryHubServer.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // POST /api/orders
    @PostMapping
    public Order place(@RequestBody Order order) {
        return orderService.place(order);
    }

    // GET /api/orders/user/{userId}
    @GetMapping("/user/{userId}")
    public List<Order> getByUser(@PathVariable String userId) {
        return orderService.getByUser(userId);
    }

    // GET /api/orders/{id}
    @GetMapping("/{id}")
    public Order getById(@PathVariable String id) {
        return orderService.getById(id);
    }

    // PATCH /api/orders/{id}/status   { "status": "PREPARING" }
    @PatchMapping("/{id}/status")
    public Order updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        return orderService.updateStatus(id, body.get("status"));
    }

    // PATCH /api/orders/{id}/cancel
    @PatchMapping("/{id}/cancel")
    public Order cancel(@PathVariable String id) {
        return orderService.cancel(id);
    }
}
