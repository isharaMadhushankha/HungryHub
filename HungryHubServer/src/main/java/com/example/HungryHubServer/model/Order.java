package com.example.HungryHubServer.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "orders")
public class Order {

    @Id
    private String id;

    private String userId;
    private String restaurantId;
    private String restaurantName;
    private List<OrderItem> items = new ArrayList<>();
    private Double totalPrice;
    private String deliveryAddress;
    private String status = "PLACED";
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt;

    // ═══════════════════════════════
    //  NEW — Payment Fields
    // ═══════════════════════════════
    private String paymentMethod = "CASH";          // CASH | CARD | ONLINE
    private String paymentStatus = "PENDING";       // PENDING | PAID | FAILED | REFUNDED
    private String cardLastFour;                     // last 4 digits: "4242"
    private String cardHolderName;
    private String transactionId;                    // unique payment reference
    private LocalDateTime paidAt;

    // ═══════════════════════════════
    //  Embedded OrderItem
    // ═══════════════════════════════
    public static class OrderItem {

        private String menuItemId;
        private String name;
        private Double price;
        private Integer quantity;

        public OrderItem() {}

        public OrderItem(String menuItemId, String name, Double price, Integer quantity) {
            this.menuItemId = menuItemId;
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        public String getMenuItemId() { return menuItemId; }
        public void setMenuItemId(String menuItemId) { this.menuItemId = menuItemId; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public Double getPrice() { return price; }
        public void setPrice(Double price) { this.price = price; }

        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }

    // ═══════════════════════════════
    //  Constructors
    // ═══════════════════════════════
    public Order() {}

    public Order(String userId, String restaurantId, String restaurantName,
                 List<OrderItem> items, Double totalPrice, String deliveryAddress) {
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.items = items;
        this.totalPrice = totalPrice;
        this.deliveryAddress = deliveryAddress;
        this.status = "PLACED";
        this.paymentMethod = "CASH";
        this.paymentStatus = "PENDING";
        this.createdAt = LocalDateTime.now();
    }

    // ═══════════════════════════════
    //  Existing Getters & Setters
    // ═══════════════════════════════
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getRestaurantId() { return restaurantId; }
    public void setRestaurantId(String restaurantId) { this.restaurantId = restaurantId; }

    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }

    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // ═══════════════════════════════
    //  NEW — Payment Getters & Setters
    // ═══════════════════════════════
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getCardLastFour() { return cardLastFour; }
    public void setCardLastFour(String cardLastFour) { this.cardLastFour = cardLastFour; }

    public String getCardHolderName() { return cardHolderName; }
    public void setCardHolderName(String cardHolderName) { this.cardHolderName = cardHolderName; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
}
