package com.playground.springshoppingcartapi.domain.mapper;

import com.playground.springshoppingcartapi.domain.dto.CartDto;
import com.playground.springshoppingcartapi.domain.dto.CartItemDto;
import com.playground.springshoppingcartapi.domain.entity.Cart;
import com.playground.springshoppingcartapi.domain.entity.CartItem;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class CartMapperImpl {
    public CartDto toDto(Cart cart) {
        Set<CartItemDto> cartItemDtos = new HashSet<>();

        for (CartItem cartItem : cart.getItems()) {
            CartItemDto cartItemDto = new CartItemDto(cartItem.getId(), cartItem.getProduct().getId(), cartItem.getQuantity());
            cartItemDtos.add(cartItemDto);
        }

        return new CartDto(cart.getId(), cart.getDateCreated().toString(), cartItemDtos);
    }
}
