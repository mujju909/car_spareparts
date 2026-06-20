package com.example.car.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.car.model.Order;
import com.example.car.repository.OrderRepository;

import java.util.List;

//@RestController
//@RequestMapping("/api/orders")
//@CrossOrigin
//public class OrderController {
//
//    @Autowired
//    private OrderRepository repo;
//
//    @PostMapping
//    public Order placeOrder(@RequestBody Order order) {
//        return repo.save(order);
//    }
//}
import org.springframework.web.bind.annotation.*;
import com.example.car.model.*;
import com.example.car.repository.*;

import java.time.LocalDate;
@RestController
@RequestMapping("/api/v1/order")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/{userId}")
    public Order placeOrder(@PathVariable Long userId) {

        List<CartItem> cartItems = cartRepo.findByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        double total = cartItems.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        // ✅ Convert CartItem → OrderItem
        List<OrderItem> orderItems = cartItems.stream().map(c -> {
            OrderItem o = new OrderItem();
            o.setProductId(c.getProductId());
            o.setName(c.getName());
            o.setPrice(c.getPrice());
            o.setQuantity(c.getQuantity());
            return o;
        }).toList();

        User user = userRepo.findById(userId).orElse(null);

        Order order = new Order();
        order.setOrderDate(LocalDate.now().toString());
        order.setStatus("Pending");
        order.setTotalPrice(total);
        order.setUser(user);
        order.setItems(orderItems);

        Order saved = orderRepo.save(order);

        // ✅ clear only this user's cart
        cartRepo.deleteAll(cartItems);

        return saved;
    }

    @GetMapping("/{userId}")
    public List<Order> getOrders(@PathVariable Long userId) {
        return orderRepo.findByUserId(userId);
    }

    @PutMapping("/{id}")
    public Order updateStatus(@PathVariable Long id, @RequestBody Order o) {

        Order order = orderRepo.findById(id).orElse(null);

        if (order != null) {
            order.setStatus(o.getStatus());
            return orderRepo.save(order);
        }

        return null;
    }
}