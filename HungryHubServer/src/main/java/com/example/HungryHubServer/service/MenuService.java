package com.example.HungryHubServer.service;

import com.example.HungryHubServer.model.MenuItem;
import com.example.HungryHubServer.repository.MenuItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MenuService {

    @Autowired
    private MenuItemRepository menuItemRepository;

    public List<MenuItem> getByRestaurant(String restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    public List<MenuItem> getAvailableByRestaurant(String restaurantId) {
        return menuItemRepository.findByRestaurantIdAndAvailableTrue(restaurantId);
    }

    public List<MenuItem> getByCategory(String restaurantId, String category) {
        return menuItemRepository.findByRestaurantIdAndCategory(restaurantId, category);
    }

    public MenuItem getById(String id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu item not found"));
    }

    public MenuItem create(MenuItem item) {
        return menuItemRepository.save(item);
    }

    public MenuItem update(String id, MenuItem updated) {
        MenuItem item = getById(id);

        if (updated.getName() != null)        item.setName(updated.getName());
        if (updated.getDescription() != null) item.setDescription(updated.getDescription());
        if (updated.getPrice() != null)       item.setPrice(updated.getPrice());
        if (updated.getCategory() != null)    item.setCategory(updated.getCategory());
        if (updated.getImageUrl() != null)    item.setImageUrl(updated.getImageUrl());
        if (updated.getAvailable() != null)   item.setAvailable(updated.getAvailable());

        return menuItemRepository.save(item);
    }

    public void delete(String id) {
        menuItemRepository.deleteById(id);
    }
}
