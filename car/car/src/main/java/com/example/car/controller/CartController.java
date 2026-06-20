package com.example.car.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.car.model.*;
import com.example.car.repository.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cart")
@CrossOrigin(origins = "http://localhost:5173")
public class CartController {

    @Autowired
    private CartRepository repo;

    @Autowired
    private UserRepository userRepo;

    // ✅ ADD TO CART
    @PostMapping("/add/{userId}")
    public CartItem add(@PathVariable Long userId, @RequestBody CartItem item) {

        User user = userRepo.findById(userId).orElse(null);
        item.setUser(user);

        return repo.save(item);
    }

    // ✅ GET USER CART
    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }

    // ✅ UPDATE QTY
    @PutMapping("/{id}")
    public CartItem update(@PathVariable Long id, @RequestBody CartItem item) {
        CartItem existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setQuantity(item.getQuantity());
            return repo.save(existing);
        }
        return null;
    }

    // ✅ DELETE ITEM
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "Deleted";
    }

    // ✅ CLEAR USER CART
    @DeleteMapping("/clear/{userId}")
    public String clearCart(@PathVariable Long userId) {
        List<CartItem> items = repo.findByUserId(userId);
        repo.deleteAll(items);
        return "Cart Cleared";
    }
}