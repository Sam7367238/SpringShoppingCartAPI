package com.playground.springshoppingcartapi.domain.mapper;

import com.playground.springshoppingcartapi.domain.dto.CartDto;
import com.playground.springshoppingcartapi.domain.entity.Cart;
import org.mapstruct.Mapper;

// @Mapper(componentModel = "spring")
public interface CartMapper {
    CartDto toDto(Cart cart);
}
