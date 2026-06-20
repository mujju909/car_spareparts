package com.example.car.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.car.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}