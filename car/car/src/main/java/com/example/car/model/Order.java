package com.example.car.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "customer_order")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderDate;
    private String status;
    private double totalPrice;

    // ✅ USER LINK
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // ✅ FIXED RELATION (IMPORTANT)
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id")   // 🔥 THIS LINE FIXES ERROR
    private List<OrderItem> items;
}