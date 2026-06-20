package com.example.car.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.car.model.CartItem;

import java.util.List;

public interface CartRepository extends JpaRepository<CartItem, Long> {

    // ✅ MULTI USER SUPPORT
    List<CartItem> findByUserId(Long userId);
}