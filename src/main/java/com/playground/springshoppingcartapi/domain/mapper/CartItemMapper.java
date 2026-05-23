package com.playground.springshoppingcartapi.domain.mapper;

import com.playground.springshoppingcartapi.domain.dto.CartItemDto;
import com.playground.springshoppingcartapi.domain.entity.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CartItemMapper {
    @Mapping(target = "productId", source = "product.id")
    CartItemDto toDto(CartItem cartItem);
}
