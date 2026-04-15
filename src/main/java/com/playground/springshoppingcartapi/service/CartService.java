package com.playground.springshoppingcartapi.service;

import com.playground.springshoppingcartapi.domain.entity.Cart;
import com.playground.springshoppingcartapi.domain.entity.CartItem;
import com.playground.springshoppingcartapi.domain.entity.Product;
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

    public Cart createCart() {
        Cart cart = new Cart();
        cart.setDateCreated(LocalDate.now());

        return cartRepository.save(cart);
    }

    public Cart getCart(UUID cartId) {
        return cartRepository.findById(cartId).orElseThrow(CartNotFoundException::new);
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
