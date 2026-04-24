package com.example.HungryHubServer.repository;

import com.example.HungryHubServer.model.Restaurant;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RestaurantRepository extends MongoRepository<Restaurant, String> {
    List<Restaurant> findByCuisineIgnoreCase(String cuisine);
    List<Restaurant> findByNameContainingIgnoreCase(String keyword);
    List<Restaurant> findByIsOpenTrue();
    boolean existsByName(String name);
}
