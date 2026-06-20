package com.example.car.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // ✅ FIX: primary key

    private Long productId;
    private String name;
    private double price;
    private int quantity;
    private String image;

    // ✅ MULTI USER LINK
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}