package com.example.HungryHubServer.controller;

import com.example.HungryHubServer.model.MenuItem;
import com.example.HungryHubServer.service.MenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    @Autowired
    private MenuService menuService;

    // GET /api/menu/restaurant/{restaurantId}
    @GetMapping("/restaurant/{restaurantId}")
    public List<MenuItem> getByRestaurant(@PathVariable String restaurantId) {
        return menuService.getAvailableByRestaurant(restaurantId);
    }

    // GET /api/menu/restaurant/{restaurantId}/all
    @GetMapping("/restaurant/{restaurantId}/all")
    public List<MenuItem> getAllByRestaurant(@PathVariable String restaurantId) {
        return menuService.getByRestaurant(restaurantId);
    }

    // GET /api/menu/{id}
    @GetMapping("/{id}")
    public MenuItem getById(@PathVariable String id) {
        return menuService.getById(id);
    }

    // POST /api/menu
    @PostMapping
    public MenuItem create(@RequestBody MenuItem item) {
        return menuService.create(item);
    }

    // PUT /api/menu/{id}
    @PutMapping("/{id}")
    public MenuItem update(@PathVariable String id, @RequestBody MenuItem item) {
        return menuService.update(id, item);
    }

    // DELETE /api/menu/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        menuService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
