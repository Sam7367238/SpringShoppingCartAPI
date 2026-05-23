package com.playground.springshoppingcartapi.controller;

import com.playground.springshoppingcartapi.domain.dto.CartDto;
import com.playground.springshoppingcartapi.domain.entity.Cart;
import com.playground.springshoppingcartapi.domain.request.CartRequest;
import com.playground.springshoppingcartapi.exception.CartNotFoundException;
import com.playground.springshoppingcartapi.exception.ProductNotFoundException;
import com.playground.springshoppingcartapi.service.CartService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/carts")
@AllArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping
    public ResponseEntity<Cart> createCart(UriComponentsBuilder uriBuilder) {
        Cart cart = cartService.createCart();

        URI uri = uriBuilder.path("/carts/{id}").buildAndExpand(cart.getId()).toUri();

        return ResponseEntity.created(uri).body(cart);
    }

    @GetMapping("/{cartId}")
    public ResponseEntity<CartDto> getCart(@PathVariable UUID cartId) {
        return ResponseEntity.ok(cartService.getCart(cartId));
    }

    @PostMapping("/{cartId}/add-to-cart")
    public ResponseEntity<Map<String, String>> addToCart(@PathVariable UUID cartId, @RequestBody CartRequest request) {
        cartService.addToCart(cartId, request.productId());

        return new ResponseEntity<>(Map.of("message", "Product has been added to cart."), HttpStatus.CREATED);
    }

    @PostMapping("/{cartId}/remove-from-cart")
    public ResponseEntity<Void> removeFromCart(@PathVariable UUID cartId, @RequestBody CartRequest request) {
        cartService.removeFromCart(cartId, request.productId());

        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(CartNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleCartNotFoundException() {
        return Map.of("error", "Cart not found.");
    }

    @ExceptionHandler(ProductNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleProductNotFoundException() {
        return Map.of("error", "Product not found.");
    }
}
