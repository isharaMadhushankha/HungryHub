package com.example.HungryHubServer.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "restaurants")
public class Restaurant {

    @Id
    private String id;

    private String name;
    private String description;
    private String cuisine;
    private String address;
    private String imageUrl;
    private Double rating = 0.0;
    private Boolean isOpen = true;
    private Double deliveryFee = 2.99;
    private Integer estimatedDeliveryMinutes = 30;

    // ── Constructors ──
    public Restaurant() {}

    public Restaurant(String name, String description, String cuisine,
                      String address, String imageUrl, Double rating,
                      Boolean isOpen, Double deliveryFee,
                      Integer estimatedDeliveryMinutes) {
        this.name = name;
        this.description = description;
        this.cuisine = cuisine;
        this.address = address;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.isOpen = isOpen;
        this.deliveryFee = deliveryFee;
        this.estimatedDeliveryMinutes = estimatedDeliveryMinutes;
    }

    // ── Getters & Setters ──
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Boolean getIsOpen() { return isOpen; }
    public void setIsOpen(Boolean isOpen) { this.isOpen = isOpen; }

    public Double getDeliveryFee() { return deliveryFee; }
    public void setDeliveryFee(Double deliveryFee) { this.deliveryFee = deliveryFee; }

    public Integer getEstimatedDeliveryMinutes() { return estimatedDeliveryMinutes; }
    public void setEstimatedDeliveryMinutes(Integer mins) { this.estimatedDeliveryMinutes = mins; }
}
