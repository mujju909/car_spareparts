package com.example.car.repository;
import com.example.car.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.car.model.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long>
{
    List<Order> findByUserId(Long userId);
}