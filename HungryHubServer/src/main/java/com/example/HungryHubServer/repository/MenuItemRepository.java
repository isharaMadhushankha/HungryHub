package com.example.HungryHubServer.repository;

import com.example.HungryHubServer.model.MenuItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MenuItemRepository extends MongoRepository<MenuItem, String> {
    List<MenuItem> findByRestaurantId(String restaurantId);
    List<MenuItem> findByRestaurantIdAndCategory(String restaurantId, String category);
    List<MenuItem> findByRestaurantIdAndAvailableTrue(String restaurantId);
}
