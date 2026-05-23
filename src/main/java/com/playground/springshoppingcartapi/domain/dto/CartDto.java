package com.playground.springshoppingcartapi.domain.dto;

import java.util.Set;
import java.util.UUID;

public record CartDto(
        UUID id,
        String dateCreated,
        Set<CartItemDto> items
) {
}
