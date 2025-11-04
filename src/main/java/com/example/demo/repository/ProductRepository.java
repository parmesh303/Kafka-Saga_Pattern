package com.example.demo.repository;


import com.example.demo.entity.Product;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.Instant;
import java.util.List;
import java.util.Optional;


public interface ProductRepository extends JpaRepository<Product, Long> {}
