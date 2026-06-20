package com.example.car.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
        import com.example.car.model.User;
import com.example.car.repository.UserRepository;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/user")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class UserController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return repo.save(user);
    }

@PostMapping("/login")
public Map<String, Object> login(@RequestBody User user) {

    System.out.println("Received user: " + user);

    Map<String, Object> response = new HashMap<>();

    if (user.getEmail() == null || user.getPassword() == null) {
        response.put("success", false);
        response.put("message", "Email or Password missing");
        return response;
    }

    User existingUser = repo.findByEmail(user.getEmail());

    if (existingUser == null) {
        response.put("success", false);
        response.put("message", "User not found");
        return response;
    }

    if (!existingUser.getPassword().equals(user.getPassword())) {
        response.put("success", false);
        response.put("message", "Invalid password");
        return response;
    }

    Map<String, Object> userMap = new HashMap<>();
    userMap.put("id", existingUser.getId());
    userMap.put("email", existingUser.getEmail());
    userMap.put("fullname", existingUser.getFullName());

    response.put("success", true);
    response.put("token", "dummy-token");
    response.put("user", userMap);

    return response;
}
}