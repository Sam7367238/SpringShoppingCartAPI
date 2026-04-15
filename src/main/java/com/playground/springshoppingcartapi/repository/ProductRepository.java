package com.playground.springshoppingcartapi.repository;

import com.playground.springshoppingcartapi.domain.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}