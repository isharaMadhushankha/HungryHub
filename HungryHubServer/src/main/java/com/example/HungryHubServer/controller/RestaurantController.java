package com.example.HungryHubServer.controller;

import com.example.HungryHubServer.model.Restaurant;
import com.example.HungryHubServer.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    // GET /api/restaurants
    @GetMapping
    public List<Restaurant> getAll() {
        return restaurantService.getAll();
    }

    // GET /api/restaurants/{id}
    @GetMapping("/{id}")
    public Restaurant getById(@PathVariable String id) {
        return restaurantService.getById(id);
    }

    // GET /api/restaurants/search?keyword=pizza
    @GetMapping("/search")
    public List<Restaurant> search(@RequestParam String keyword) {
        return restaurantService.searchByName(keyword);
    }

    // GET /api/restaurants/cuisine?type=Italian
    @GetMapping("/cuisine")
    public List<Restaurant> byCuisine(@RequestParam String type) {
        return restaurantService.getByCuisine(type);
    }

    // GET /api/restaurants/open
    @GetMapping("/open")
    public List<Restaurant> getOpen() {
        return restaurantService.getOpen();
    }

    // POST /api/restaurants
    @PostMapping
    public Restaurant create(@RequestBody Restaurant restaurant) {
        return restaurantService.create(restaurant);
    }

    // PUT /api/restaurants/{id}
    @PutMapping("/{id}")
    public Restaurant update(@PathVariable String id, @RequestBody Restaurant restaurant) {
        return restaurantService.update(id, restaurant);
    }

    // DELETE /api/restaurants/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        restaurantService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
