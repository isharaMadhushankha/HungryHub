package com.example.HungryHubServer.service;

import com.example.HungryHubServer.model.User;
import com.example.HungryHubServer.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // ── Register ──
    public Map<String, Object> register(User user) {
        Map<String, Object> response = new HashMap<>();

        if (userRepository.existsByUsername(user.getUsername())) {
            response.put("success", false);
            response.put("message", "Username already taken");
            return response;
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            response.put("success", false);
            response.put("message", "Email already registered");
            return response;
        }

        User saved = userRepository.save(user);

        response.put("success", true);
        response.put("message", "Registration successful");
        response.put("user", sanitize(saved));
        return response;
    }

    // ── Login ──
    public Map<String, Object> login(String username, String password) {
        Map<String, Object> response = new HashMap<>();

        Optional<User> opt = userRepository.findByUsername(username);

        if (opt.isEmpty() || !opt.get().getPassword().equals(password)) {
            response.put("success", false);
            response.put("message", "Invalid username or password");
            return response;
        }

        response.put("success", true);
        response.put("message", "Login successful");
        response.put("user", sanitize(opt.get()));
        return response;
    }

    // ── Get by ID ──
    public Optional<User> getById(String id) {
        return userRepository.findById(id);
    }

    // ── Update profile ──
    public User update(String id, User updated) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (updated.getFullName() != null) user.setFullName(updated.getFullName());
        if (updated.getAddress() != null)  user.setAddress(updated.getAddress());
        if (updated.getPhone() != null)    user.setPhone(updated.getPhone());

        return userRepository.save(user);
    }

    // ── Strip password before sending to frontend ──
    private Map<String, Object> sanitize(User u) {
        Map<String, Object> map = new HashMap<>();
        map.put("id", u.getId());
        map.put("username", u.getUsername());
        map.put("email", u.getEmail());
        map.put("fullName", u.getFullName());
        map.put("address", u.getAddress());
        map.put("phone", u.getPhone());
        map.put("role", u.getRole());
        return map;
    }
}
