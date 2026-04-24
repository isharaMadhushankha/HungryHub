package com.example.HungryHubServer.service;

import com.example.HungryHubServer.model.Restaurant;
import com.example.HungryHubServer.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    public List<Restaurant> getAll() {
        return restaurantRepository.findAll();
    }

    public Restaurant getById(String id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    public List<Restaurant> searchByName(String keyword) {
        return restaurantRepository.findByNameContainingIgnoreCase(keyword);
    }

    public List<Restaurant> getByCuisine(String cuisine) {
        return restaurantRepository.findByCuisineIgnoreCase(cuisine);
    }

    public List<Restaurant> getOpen() {
        return restaurantRepository.findByIsOpenTrue();
    }

    public Restaurant create(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public Restaurant update(String id, Restaurant updated) {
        Restaurant r = getById(id);

        if (updated.getName() != null)        r.setName(updated.getName());
        if (updated.getDescription() != null) r.setDescription(updated.getDescription());
        if (updated.getCuisine() != null)     r.setCuisine(updated.getCuisine());
        if (updated.getAddress() != null)     r.setAddress(updated.getAddress());
        if (updated.getImageUrl() != null)    r.setImageUrl(updated.getImageUrl());
        if (updated.getRating() != null)      r.setRating(updated.getRating());
        if (updated.getIsOpen() != null)      r.setIsOpen(updated.getIsOpen());
        if (updated.getDeliveryFee() != null) r.setDeliveryFee(updated.getDeliveryFee());
        if (updated.getEstimatedDeliveryMinutes() != null)
            r.setEstimatedDeliveryMinutes(updated.getEstimatedDeliveryMinutes());

        return restaurantRepository.save(r);
    }

    public void delete(String id) {
        restaurantRepository.deleteById(id);
    }
}
