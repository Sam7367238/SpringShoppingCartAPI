package com.playground.springshoppingcartapi.domain.dto;

public record CartItemDto(
        Long id,
        Long productId,
        Integer quantity
) {
}
