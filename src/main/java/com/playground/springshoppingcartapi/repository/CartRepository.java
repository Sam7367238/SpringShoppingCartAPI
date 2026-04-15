package com.playground.springshoppingcartapi.repository;

import com.playground.springshoppingcartapi.domain.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CartRepository extends JpaRepository<Cart, UUID> {

}