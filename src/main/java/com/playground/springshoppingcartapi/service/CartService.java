package com.playground.springshoppingcartapi.service;

import com.playground.springshoppingcartapi.domain.dto.CartDto;
import com.playground.springshoppingcartapi.domain.dto.CartItemDto;
import com.playground.springshoppingcartapi.domain.entity.Cart;
import com.playground.springshoppingcartapi.domain.entity.CartItem;
import com.playground.springshoppingcartapi.domain.entity.Product;
import com.playground.springshoppingcartapi.domain.mapper.CartItemMapper;
import com.playground.springshoppingcartapi.domain.mapper.CartMapper;
import com.playground.springshoppingcartapi.domain.mapper.CartMapperImpl;
import com.playground.springshoppingcartapi.exception.CartNotFoundException;
import com.playground.springshoppingcartapi.exception.ProductNotFoundException;
import com.playground.springshoppingcartapi.repository.CartRepository;
import com.playground.springshoppingcartapi.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@AllArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final ProductRepository productRepository;
    // private final CartMapper cartMapper;
    private final CartItemMapper cartItemMapper;
    private final CartMapperImpl cartMapperImpl;

    public Cart createCart() {
        Cart cart = new Cart();
        cart.setDateCreated(LocalDate.now());

        return cartRepository.save(cart);
    }

    public CartDto getCart(UUID cartId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(CartNotFoundException::new);

        return cartMapperImpl.toDto(cart);
    }

    public void addToCart(UUID cartId, Long productId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(CartNotFoundException::new);
        Product product = productRepository.findById(productId).orElseThrow(ProductNotFoundException::new);

        cart.addItem(product);

        cartRepository.save(cart);
    }

    public void removeFromCart(UUID cartId, Long productId) {
        Cart cart = cartRepository.findById(cartId).orElseThrow(CartNotFoundException::new);
        Product product = productRepository.findById(productId).orElseThrow(ProductNotFoundException::new);

        cart.removeItem(product);

        cartRepository.save(cart);
    }
}
